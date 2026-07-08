package io.phanisment.voicecaster.network;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import static io.phanisment.voicecaster.VoiceCaster.id;

import io.netty.buffer.ByteBuf;

public record OutputVoiceNetwork(String output) implements CustomPacketPayload {
	public static final CustomPacketPayload.Type<OutputVoiceNetwork> ID = new CustomPacketPayload.Type<>(id("output_voice"));
	public static final StreamCodec<ByteBuf, OutputVoiceNetwork> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, OutputVoiceNetwork::output, OutputVoiceNetwork::new);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return ID;
	}
}
