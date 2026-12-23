package com.ahautosell;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class AutoSellConfig {
    private static final Path FILE = Path.of("config", "ahautosell.properties");

    public int price = 5000;
    public boolean enabled = false;

    public static AutoSellConfig load() {
        AutoSellConfig config = new AutoSellConfig();
        if (!Files.exists(FILE)) return config;

        Properties properties = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            properties.load(in);
            config.price = Math.max(1, Integer.parseInt(properties.getProperty("price", "5000")));
            config.enabled = Boolean.parseBoolean(properties.getProperty("enabled", "false"));
        } catch (Exception ignored) {
            // Keep safe defaults if the file is missing or malformed.
        }
        return config;
    }

    public void save() {
        Properties properties = new Properties();
        properties.setProperty("price", Integer.toString(Math.max(1, price)));
        properties.setProperty("enabled", Boolean.toString(enabled));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                properties.store(out, "AH AutoSell settings");
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not save AH AutoSell config", e);
        }
    }
}
