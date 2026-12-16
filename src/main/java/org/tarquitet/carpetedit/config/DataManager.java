package org.tarquitet.carpetedit.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class DataManager {
    private static final Logger LOGGER = LoggerFactory.getLogger("CarpetEditAddon");
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("carpet-edit-addon.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static Map<String, String> config = new HashMap<>();

    public static void load() {
        try {
            if (Files.exists(CONFIG_PATH)) {
                Map<String, String> loaded = GSON.fromJson(
                        new FileReader(CONFIG_PATH.toFile()),
                        new com.google.gson.reflect.TypeToken<Map<String, String>>(){}.getType()
                );
                if (loaded != null) config = loaded;
            } else {
                config.put("base_folder", "config/carpet-edit-addon");
                save();
            }
            String baseFolder = config.getOrDefault("base_folder", "config/carpet-edit-addon");
            Files.createDirectories(FabricLoader.getInstance().getGameDir().resolve(baseFolder));
        } catch (Exception e) {
            LOGGER.error("Failed to load config, using defaults", e);
            config.put("base_folder", "config/carpet-edit-addon");
        }
    }

    private static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (FileWriter writer = new FileWriter(CONFIG_PATH.toFile())) {
                GSON.toJson(config, writer);
            }
        } catch (Exception e) {
            LOGGER.error("Failed to save config", e);
        }
    }

    public static String get(String key) {
        return config.getOrDefault(key, "");
    }
}