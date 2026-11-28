package pl.endernoch.hotbarnumbers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

/** Settings, kept in config/hotbar-numbers.json. */
public final class Config {
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("hotbar-numbers.json");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static Config instance;

	/** Size of the numbers in percent, 50-200. */
	public int size = 100;
	/** Opacity in percent, 0-100; 0 hides the numbers. */
	public int opacity = 100;
	/** Draw the numbers behind the items instead of over them. */
	public boolean behindItems = false;

	public static Config get() {
		if (instance == null) {
			instance = load();
		}
		return instance;
	}

	private static Config load() {
		if (Files.exists(FILE)) {
			try (Reader reader = Files.newBufferedReader(FILE)) {
				Config config = GSON.fromJson(reader, Config.class);
				if (config != null) {
					config.size = Math.clamp(config.size, 50, 200);
					config.opacity = Math.clamp(config.opacity, 0, 100);
					return config;
				}
			} catch (IOException | RuntimeException e) {
				HotbarNumbers.LOGGER.warn("Could not read {}, using defaults", FILE, e);
			}
		}
		return new Config();
	}

	public void save() {
		try {
			Files.createDirectories(FILE.getParent());
			try (Writer writer = Files.newBufferedWriter(FILE)) {
				GSON.toJson(this, writer);
			}
		} catch (IOException e) {
			HotbarNumbers.LOGGER.warn("Could not save {}", FILE, e);
		}
	}
}
