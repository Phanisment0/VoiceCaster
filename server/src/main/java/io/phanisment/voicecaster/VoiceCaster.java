package io.phanisment.voicecaster;

import org.bukkit.plugin.java.JavaPlugin;

public class VoiceCaster extends JavaPlugin {
	public static VoiceCaster INSTANCE;

	@Override
	public void onEnable() {
		INSTANCE = this;
	}

	public static VoiceCaster instance() {
		return INSTANCE;
	}
}
