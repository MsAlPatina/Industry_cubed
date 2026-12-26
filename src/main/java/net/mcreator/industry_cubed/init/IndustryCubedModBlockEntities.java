/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.industry_cubed.block.entity.*;
import net.mcreator.industry_cubed.IndustryCubedMod;

@EventBusSubscriber
public class IndustryCubedModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, IndustryCubedMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CKBhydroelectricturbineBlockEntity>> CK_BHYDROELECTRICTURBINE = register("ck_bhydroelectricturbine", IndustryCubedModBlocks.CK_BHYDROELECTRICTURBINE,
			(pos, state) -> new CKBhydroelectricturbineBlockEntity(null, pos, state));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PipeBlockEntity>> PIPE = register("pipe", IndustryCubedModBlocks.PIPE, PipeBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BufferBlockEntity>> BUFFER = register("buffer", IndustryCubedModBlocks.BUFFER, BufferBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LockablecasingBlockEntity>> LOCKABLECASING = register("lockablecasing", IndustryCubedModBlocks.LOCKABLECASING, LockablecasingBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PipyBlockEntity>> PIPY = register("pipy", IndustryCubedModBlocks.PIPY, PipyBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CKBpenstockgateBlockEntity>> CK_BPENSTOCKGATE = register("ck_bpenstockgate", IndustryCubedModBlocks.CK_BPENSTOCKGATE,
			(pos, state) -> new CKBpenstockgateBlockEntity(null, pos, state));

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CK_BHYDROELECTRICTURBINE.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, PIPE.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, BUFFER.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, LOCKABLECASING.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, PIPY.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CK_BPENSTOCKGATE.get(), SidedInvWrapper::new);
	}
}