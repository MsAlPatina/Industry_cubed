package com.mcwwpg.labelsign;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.Arrays;

public class LabelSignBlockEntity extends BlockEntity {
	private String template = LabelSigns.DEFAULT_TEMPLATE;
	private final String[] lines = new String[LabelSigns.MAX_LINES];

	public LabelSignBlockEntity(BlockPos pos, BlockState state) {
		super(LabelSigns.BLOCK_ENTITY, pos, state);
		Arrays.fill(lines, "");
	}

	public String getTemplate() {
		return template;
	}

	public void setTemplate(String template) {
		String next = template == null || template.isBlank() ? LabelSigns.DEFAULT_TEMPLATE : template;
		if (next.equals(this.template))
			return;
		this.template = next;
		sync();
	}

	public String getLine(int index) {
		return index >= 0 && index < lines.length ? lines[index] : "";
	}

	public void setLine(int index, String text) {
		if (index < 0 || index >= lines.length)
			return;
		String next = clean(text);
		if (next.equals(lines[index]))
			return;
		lines[index] = next;
		sync();
	}

	public void setLines(List<String> newLines) {
		boolean changed = false;
		for (int i = 0; i < lines.length; i++) {
			String next = i < newLines.size() ? clean(newLines.get(i)) : "";
			if (!next.equals(lines[i])) {
				lines[i] = next;
				changed = true;
			}
		}
		if (changed)
			sync();
	}

	private static String clean(String s) {
		if (s == null)
			return "";
		return s.length() > LabelSigns.MAX_LINE_LENGTH ? s.substring(0, LabelSigns.MAX_LINE_LENGTH) : s;
	}

	private void sync() {
		setChanged();
		if (level != null)
			level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
	}

	@Override
	protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
		super.saveAdditional(tag, registries);
		tag.putString("Template", template);
		ListTag list = new ListTag();
		for (String line : lines)
			list.add(StringTag.valueOf(line));
		tag.put("Lines", list);
	}

	@Override
	protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
		super.loadAdditional(tag, registries);
		if (tag.contains("Template"))
			template = tag.getString("Template");
		ListTag list = tag.getList("Lines", Tag.TAG_STRING);
		for (int i = 0; i < lines.length; i++)
			lines[i] = i < list.size() ? clean(list.getString(i)) : "";
	}

	@Override
	public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
		return saveWithoutMetadata(registries);
	}

	@Override
	public Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}
}