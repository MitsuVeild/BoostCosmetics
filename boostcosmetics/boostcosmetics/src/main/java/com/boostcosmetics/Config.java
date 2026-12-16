package com.boostcosmetics;

import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.Path;
import java.util.Properties;

public class Config {
    public static final int MAX_FPS = 1000;
    public static int fpsCap = 1000;      // 10..1000
    public static boolean uncap = true;   // use our cap instead of vanilla's 260 limit
    public static boolean boost = true;   // apply low-lag settings on startup
    public static int cosmetic = 0;       // index into Cosmetics.ALL, -1 = none

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("boostcosmetics.properties");
    }

    public static void load() {
        try (InputStream in = new FileInputStream(file().toFile())) {
            Properties p = new Properties();
            p.load(in);
            fpsCap = clamp(Integer.parseInt(p.getProperty("fpsCap", "1000")));
            uncap = Boolean.parseBoolean(p.getProperty("uncap", "true"));
            boost = Boolean.parseBoolean(p.getProperty("boost", "true"));
            cosmetic = Integer.parseInt(p.getProperty("cosmetic", "0"));
        } catch (Exception ignored) {}
    }

    public static void save() {
        try (OutputStream out = new FileOutputStream(file().toFile())) {
            Properties p = new Properties();
            p.setProperty("fpsCap", String.valueOf(fpsCap));
            p.setProperty("uncap", String.valueOf(uncap));
            p.setProperty("boost", String.valueOf(boost));
            p.setProperty("cosmetic", String.valueOf(cosmetic));
            p.store(out, "Boost Cosmetics");
        } catch (Exception ignored) {}
    }

    public static int clamp(int v) { return Math.max(10, Math.min(MAX_FPS, v)); }
}
