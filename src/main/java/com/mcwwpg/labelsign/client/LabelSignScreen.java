package com.mcwwpg.labelsign.client;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;
import java.util.ArrayList;

import com.mcwwpg.labelsign.SetLabelTextPayload;
import com.mcwwpg.labelsign.LabelSigns;
import com.mcwwpg.labelsign.LabelSignBlockEntity;

/** One text box per line the template allows. Closing the screen (Done or Esc) sends the text to the server. */
public class LabelSignScreen extends Screen {
	private final LabelSignBlockEntity sign;
	private final List<EditBox> boxes = new ArrayList<>();

	public LabelSignScreen(LabelSignBlockEntity sign) {
		super(Component.literal("Edit label sign"));
		this.sign = sign;
	}

	@Override
	protected void init() {
		boxes.clear();
		LabelTemplate t = LabelTemplates.get(sign.getTemplate());
		int lines = t == null ? 4 : Math.min(t.maxLines(), LabelSigns.MAX_LINES);
		for (int i = 0; i < lines; i++) {
			EditBox box = new EditBox(font, width / 2 - 100, 40 + i * 24, 200, 20, Component.literal("Line " + (i + 1)));
			box.setMaxLength(LabelSigns.MAX_LINE_LENGTH);
			box.setValue(sign.getLine(i));
			boxes.add(box);
			addRenderableWidget(box);
		}
		if (!boxes.isEmpty())
			setInitialFocus(boxes.get(0));
		addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> onClose()).bounds(width / 2 - 100, 40 + lines * 24 + 10, 200, 20).build());
	}

	@Override
	public void onClose() {
		List<String> lines = new ArrayList<>();
		for (EditBox box : boxes)
			lines.add(box.getValue());
		PacketDistributor.sendToServer(new SetLabelTextPayload(sign.getBlockPos(), lines));
		super.onClose();
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
		super.render(graphics, mouseX, mouseY, partialTick);
		graphics.drawCenteredString(font, title, width / 2, 20, 0xFFFFFF);
	}
}