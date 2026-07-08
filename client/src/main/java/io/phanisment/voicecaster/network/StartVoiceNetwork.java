package io.phanisment.voicecaster.network;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import static io.phanisment.voicecaster.VoiceCaster.id;

import io.netty.buffer.ByteBuf;

public record StartVoiceNetwork(String grammar) implements CustomPacketPayload {
	public static final CustomPacketPayload.Type<StartVoiceNetwork> ID = new CustomPacketPayload.Type<>(id("start_voice"));
	public static final StreamCodec<ByteBuf, StartVoiceNetwork> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, StartVoiceNetwork::grammar, StartVoiceNetwork::new);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return ID;
	}
}
