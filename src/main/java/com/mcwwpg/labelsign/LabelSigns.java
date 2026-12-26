package com.mcwwpg.labelsign;

import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponentType;

import java.util.List;

import com.mojang.serialization.Codec;

/**
 * Registers the label sign block, item, block entity, template data component and packet.
 * Uses RegisterEvent instead of DeferredRegister so it needs no hook in the generated main class.
 */
@EventBusSubscriber(modid = "industry_cubed", bus = EventBusSubscriber.Bus.MOD)
public final class LabelSigns {
	public static final String MODID = "industry_cubed";
	public static final int MAX_LINES = 8;
	public static final int MAX_LINE_LENGTH = 64;
	public static final String DEFAULT_TEMPLATE = "notice";
	public static final DataComponentType<String> TEMPLATE = DataComponentType.<String>builder().persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8).build();
	// Created inside RegisterEvent, never in static initializers: Block/Item constructors create intrusive
	// registry holders, which fails ("Registry is already frozen") if run during mod construction.
	public static LabelSignBlock BLOCK;
	public static Item ITEM;
	public static BlockEntityType<LabelSignBlockEntity> BLOCK_ENTITY;

	private LabelSigns() {
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MODID, path);
	}

	public static ItemStack stack(String template) {
		ItemStack stack = new ItemStack(ITEM);
		stack.set(TEMPLATE, template);
		return stack;
	}

	@SubscribeEvent
	public static void register(RegisterEvent event) {
		event.register(Registries.DATA_COMPONENT_TYPE, helper -> helper.register(id("label_template"), TEMPLATE));
		event.register(Registries.BLOCK, helper -> {
			BLOCK = new LabelSignBlock(BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.METAL).noOcclusion().pushReaction(PushReaction.DESTROY));
			helper.register(id("label_sign"), BLOCK);
		});
		event.register(Registries.ITEM, helper -> {
			ITEM = new LabelSignItem(BLOCK, new Item.Properties());
			helper.register(id("label_sign"), ITEM);
		});
		event.register(Registries.BLOCK_ENTITY_TYPE, helper -> {
			BLOCK_ENTITY = BlockEntityType.Builder.of(LabelSignBlockEntity::new, BLOCK).build(null);
			helper.register(id("label_sign"), BLOCK_ENTITY);
		});
	}

	@SubscribeEvent
	public static void payloads(RegisterPayloadHandlersEvent event) {
		event.registrar("1").playToServer(SetLabelTextPayload.TYPE, SetLabelTextPayload.CODEC, SetLabelTextPayload::handle);
	}

	@SubscribeEvent
	public static void creativeTab(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() != CreativeModeTabs.FUNCTIONAL_BLOCKS)
			return;
		// One entry per label_templates/*.json found in the client's resources. Falls back to the default
		// template if the list is empty or not available yet (the tab is rebuilt when you join a world).
		List<String> ids = List.of();
		if (FMLEnvironment.dist == Dist.CLIENT)
			ids = com.mcwwpg.labelsign.client.LabelSignClient.listTemplates();
		if (ids.isEmpty())
			ids = List.of(DEFAULT_TEMPLATE);
		for (String id : ids)
			event.accept(stack(id));
	}

	public static class LabelSignItem extends BlockItem {
		public LabelSignItem(LabelSignBlock block, Item.Properties properties) {
			super(block, properties);
		}

		@Override
		public Component getName(ItemStack stack) {
			String template = stack.get(TEMPLATE);
			return Component.literal("Label Sign" + (template == null ? "" : " (" + template + ")"));
		}
	}
}