package com.mcwwpg.labelsign.client;

import org.slf4j.Logger;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

import com.mojang.logging.LogUtils;

import com.mcwwpg.labelsign.LabelSigns;

import com.google.gson.JsonParser;
import com.google.gson.JsonObject;

/**
 * Loads assets/MODID/label_templates/ID.json on the client and caches it. Cleared on resource reload.
 * A missing or broken template logs one warning and returns a plain white fallback panel.
 */
public final class LabelTemplates {
	private static final Logger LOGGER = LogUtils.getLogger();
	private static final Map<String, Optional<LabelTemplate>> CACHE = new HashMap<>();
	/** Used when a template is missing or broken, so a sign is never invisible. Plain white panel. */
	private static final LabelTemplate FALLBACK = new LabelTemplate(ResourceLocation.withDefaultNamespace("textures/block/white_concrete.png"), 160, 120, 10, 10, 140, 100, 4, 0x111111, "center", "top", null);

	private LabelTemplates() {
	}

	public static void clear() {
		CACHE.clear();
	}

	public static LabelTemplate get(String id) {
		return CACHE.computeIfAbsent(id, LabelTemplates::load).orElse(FALLBACK);
	}

	private static Optional<LabelTemplate> load(String id) {
		ResourceLocation file = ResourceLocation.tryBuild(LabelSigns.MODID, "label_templates/" + id + ".json");
		if (file == null) {
			LOGGER.warn("[labelsign] Invalid template id '{}'", id);
			return Optional.empty();
		}
		try (var reader = Minecraft.getInstance().getResourceManager().openAsReader(file)) {
			JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
			JsonObject text = root.getAsJsonObject("text");
			String tex = root.get("texture").getAsString();
			ResourceLocation texture = tex.contains(":") ? ResourceLocation.parse(tex) : ResourceLocation.fromNamespaceAndPath(LabelSigns.MODID, tex);
			int color = Integer.parseInt(text.get("color").getAsString().replace("#", ""), 16);
			return Optional.of(new LabelTemplate(texture, root.get("textureWidth").getAsInt(), root.get("textureHeight").getAsInt(), text.get("x").getAsInt(), text.get("y").getAsInt(), text.get("width").getAsInt(), text.get("height").getAsInt(),
					Math.max(1, Math.min(LabelSigns.MAX_LINES, text.get("maxLines").getAsInt())), color, text.has("align") ? text.get("align").getAsString() : "center", text.has("valign") ? text.get("valign").getAsString() : "top",
					text.has("font") ? ResourceLocation.parse(text.get("font").getAsString()) : null));
		} catch (Exception e) {
			LOGGER.warn("[labelsign] Template '{}' could not be loaded from {}: {}", id, file, e.toString());
			return Optional.empty();
		}
	}
}