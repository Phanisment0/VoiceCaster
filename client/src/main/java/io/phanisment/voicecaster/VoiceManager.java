package io.phanisment.voicecaster;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.TargetDataLine;

import org.vosk.Model;
import org.vosk.Recognizer;

import io.phanisment.voicecaster.network.OutputVoiceNetwork;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class VoiceManager {
	private static final String MODEL_LOC = "config/voicecaster/model";
	private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor();

	private static Model model;
	private static TargetDataLine microphone;

	private static volatile boolean running;

	public static void load() throws IOException, LineUnavailableException {
		File folder = new File(MODEL_LOC);

		if (!folder.exists()) folder.mkdirs();

		File readme = new File(folder, "README");

		if (!readme.exists()) throw new FileNotFoundException("Vosk Model not found.\nInstall a model in: " + MODEL_LOC);

		model = new Model(MODEL_LOC);

		AudioFormat format = new AudioFormat(16000.0f, 16, 1, true, false);

		DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
		if (!AudioSystem.isLineSupported(info)) throw new IOException("Microphone format is not supported.");

		microphone = (TargetDataLine) AudioSystem.getLine(info);
		microphone.open(format);
	}

	public static void start() {
		if (running) return;
		running = true;

		EXECUTOR.submit(() -> {
			byte[] buffer = new byte[4096];

			try (Recognizer recognizer = new Recognizer(model, 16000)) {
				microphone.start();
				while (running) {
					int read = microphone.read(buffer, 0, buffer.length);
					if (read <= 0) continue;
					if (recognizer.acceptWaveForm(buffer, read)) {
						String result = recognizer.getResult();
						ClientPlayNetworking.send(new OutputVoiceNetwork(result));
					}
				}
				microphone.stop();
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public static void stop() {
		running = false;
	}

	public static boolean isRunning() {
		return running;
	}

	public static void unload() {
		stop();

		if (microphone != null) {
			microphone.close();
		}

		if (model != null) {
			model.close();
		}

		EXECUTOR.shutdown();
	}
}