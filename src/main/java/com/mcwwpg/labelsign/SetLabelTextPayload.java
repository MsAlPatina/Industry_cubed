package com.mcwwpg.labelsign;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.core.BlockPos;

import java.util.List;

import io.netty.buffer.ByteBuf;

/** Client to server: the lines typed in the edit screen. */
public record SetLabelTextPayload(BlockPos pos, List<String> lines) implements CustomPacketPayload {
	public static final CustomPacketPayload.Type<SetLabelTextPayload> TYPE = new CustomPacketPayload.Type<>(LabelSigns.id("set_label_text"));
	public static final StreamCodec<ByteBuf, SetLabelTextPayload> CODEC = StreamCodec.composite(BlockPos.STREAM_CODEC, SetLabelTextPayload::pos, ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list(LabelSigns.MAX_LINES)), SetLabelTextPayload::lines,
			SetLabelTextPayload::new);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void handle(SetLabelTextPayload payload, IPayloadContext context) {
		context.enqueueWork(() -> {
			Player player = context.player();
			Level level = player.level();
			if (player.distanceToSqr(Vec3.atCenterOf(payload.pos())) > 64.0 || !level.isLoaded(payload.pos()))
				return;
			if (level.getBlockEntity(payload.pos()) instanceof LabelSignBlockEntity sign)
				sign.setLines(payload.lines());
		});
	}
}