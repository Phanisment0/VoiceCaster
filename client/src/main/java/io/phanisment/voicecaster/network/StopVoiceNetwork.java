package io.phanisment.voicecaster.network;

import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import static io.phanisment.voicecaster.VoiceCaster.id;

import io.netty.buffer.ByteBuf;

public record StopVoiceNetwork() implements CustomPacketPayload {
	public static final CustomPacketPayload.Type<StartVoiceNetwork> ID = new CustomPacketPayload.Type<>(id("stop_voice"));
	public static final StreamCodec<ByteBuf, StopVoiceNetwork> CODEC = StreamCodec.unit(new StopVoiceNetwork());

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return ID;
	}
}
