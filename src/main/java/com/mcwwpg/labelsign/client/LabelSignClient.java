package com.mcwwpg.labelsign.client;

import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.core.BlockPos;
import net.minecraft.client.Minecraft;

import java.util.List;
import java.util.Collections;
import java.util.ArrayList;

import com.mcwwpg.labelsign.LabelSigns;
import com.mcwwpg.labelsign.LabelSignBlockEntity;

@EventBusSubscriber(modid = "industry_cubed", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class LabelSignClient {
	private LabelSignClient() {
	}

	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(LabelSigns.BLOCK_ENTITY, LabelSignRenderer::new);
	}

	@SubscribeEvent
	public static void registerReloadListener(RegisterClientReloadListenersEvent event) {
		event.registerReloadListener((ResourceManagerReloadListener) manager -> LabelTemplates.clear());
	}

	/** Template ids (file names without .json) found under assets/MODID/label_templates/, sorted. */
	public static List<String> listTemplates() {
		List<String> ids = new ArrayList<>();
		try {
			var found = Minecraft.getInstance().getResourceManager().listResources("label_templates", rl -> rl.getNamespace().equals(LabelSigns.MODID) && rl.getPath().endsWith(".json"));
			for (var rl : found.keySet()) {
				String path = rl.getPath();
				ids.add(path.substring("label_templates/".length(), path.length() - ".json".length()));
			}
		} catch (RuntimeException e) {
			// resource manager not ready yet; caller falls back to the default template
		}
		Collections.sort(ids);
		return ids;
	}

	public static void open(BlockPos pos) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.level != null && mc.level.getBlockEntity(pos) instanceof LabelSignBlockEntity sign)
			mc.setScreen(new LabelSignScreen(sign));
	}
}