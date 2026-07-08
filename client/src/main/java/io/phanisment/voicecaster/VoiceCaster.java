package io.phanisment.voicecaster;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.resources.Identifier;

import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.phanisment.voicecaster.network.StartVoiceNetwork;
import io.phanisment.voicecaster.network.StopVoiceNetwork;

public class VoiceCaster implements ClientModInitializer {
	public static final String MOD_ID = "voicecaster";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(StartVoiceNetwork.ID, (payload, context) -> {
			LOGGER.info("Start Voice");
		});
		ClientPlayNetworking.registerGlobalReceiver(StopVoiceNetwork.ID, (payload, context) -> {
			LOGGER.info("Stop Voice");
		});
		
	}

	
	public static Identifier id(@NonNull String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
