package com.mcwwpg.labelsign.client;

import net.minecraft.resources.ResourceLocation;

/**
 * One sign design. All rectangle values are in texture pixels; the text rect is where typed lines go.
 * font may be null (default Minecraft font). valign is top, middle or bottom.
 */
public record LabelTemplate(ResourceLocation texture, int texWidth, int texHeight, int textX, int textY, int textWidth, int textHeight, int maxLines, int color, String align, String valign, ResourceLocation font) {
}