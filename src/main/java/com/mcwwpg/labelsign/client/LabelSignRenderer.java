package com.mcwwpg.labelsign.client;

import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.Component;
import net.minecraft.core.Direction;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.gui.Font;

import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

import com.mcwwpg.labelsign.LabelSigns;
import com.mcwwpg.labelsign.LabelSignBlockEntity;
import com.mcwwpg.labelsign.LabelSignBlock;

/**
 * Draws the template texture on the front face, then the typed lines inside the template's text rectangle.
 * Local frame: the sign faces +Z (south) with its back at z = 0; the pose is rotated per FACING.
 * Assumes templates are 4:3 to match the 16x12 px panel.
 */
public class LabelSignRenderer implements BlockEntityRenderer<LabelSignBlockEntity> {
	private static final float Z = 1f / 16f + 0.001f;
	private static final float Y_BOTTOM = 2f / 16f;
	private static final float Y_TOP = 14f / 16f;
	private final Font font;

	public LabelSignRenderer(BlockEntityRendererProvider.Context context) {
		this.font = context.getFont();
	}

	@Override
	public void render(LabelSignBlockEntity sign, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
		LabelTemplate t = LabelTemplates.get(sign.getTemplate());
		if (t == null)
			return;
		Direction facing = sign.getBlockState().getValue(LabelSignBlock.FACING);
		pose.pushPose();
		pose.translate(0.5, 0.5, 0.5);
		pose.mulPose(Axis.YP.rotationDegrees(-facing.toYRot()));
		pose.translate(-0.5, -0.5, -0.5);
		VertexConsumer vc = buffers.getBuffer(RenderType.entityCutoutNoCull(t.texture()));
		PoseStack.Pose p = pose.last();
		vertex(vc, p, 0f, Y_BOTTOM, 0f, 1f, light);
		vertex(vc, p, 1f, Y_BOTTOM, 1f, 1f, light);
		vertex(vc, p, 1f, Y_TOP, 1f, 0f, light);
		vertex(vc, p, 0f, Y_TOP, 0f, 0f, light);
		// Pixel space: origin at the panel's top-left, +x right, +y down, 1 block = texWidth pixels.
		float s = 1f / t.texWidth();
		pose.translate(0f, Y_TOP, Z + 0.002f);
		pose.scale(s, -s, s);
		int lines = Math.min(t.maxLines(), LabelSigns.MAX_LINES);
		float lineH = t.textHeight() / (float) lines;
		int used = 0; // lines up to the last non-empty one, for vertical alignment
		for (int i = 0; i < lines; i++)
			if (!sign.getLine(i).isEmpty())
				used = i + 1;
		float yShift = switch (t.valign()) {
			case "middle" -> (t.textHeight() - used * lineH) / 2f;
			case "bottom" -> t.textHeight() - used * lineH;
			default -> 0f;
		};
		for (int i = 0; i < lines; i++) {
			String raw = sign.getLine(i);
			if (raw.isEmpty())
				continue;
			Component line = t.font() == null ? Component.literal(raw) : Component.literal(raw).withStyle(Style.EMPTY.withFont(t.font()));
			int w = Math.max(1, font.width(line));
			float fs = Math.min(lineH * 0.85f / font.lineHeight, t.textWidth() / (float) w);
			float tw = w * fs;
			float x = t.textX() + switch (t.align()) {
				case "left" -> 0f;
				case "right" -> t.textWidth() - tw;
				default -> (t.textWidth() - tw) / 2f;
			};
			float y = t.textY() + yShift + i * lineH + (lineH - font.lineHeight * fs) / 2f;
			pose.pushPose();
			pose.translate(x, y, 0f);
			pose.scale(fs, fs, 1f);
			font.drawInBatch(line, 0f, 0f, t.color(), false, pose.last().pose(), buffers, Font.DisplayMode.POLYGON_OFFSET, 0, light);
			pose.popPose();
		}
		pose.popPose();
	}

	// Normal points up on purpose: entity lighting shades by normal, and up gives full, flat brightness.
	private static void vertex(VertexConsumer vc, PoseStack.Pose p, float x, float y, float u, float v, int light) {
		vc.addVertex(p, x, y, Z).setColor(255, 255, 255, 255).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(p, 0f, 1f, 0f);
	}
}