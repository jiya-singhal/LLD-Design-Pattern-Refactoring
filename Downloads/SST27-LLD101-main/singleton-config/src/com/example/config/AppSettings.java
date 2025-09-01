package com.example.config;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class AppSettings implements Serializable {
    private static final long serialVersionUID = 1L;

    private static volatile AppSettings INSTANCE;

    private final Properties props = new Properties();

    private AppSettings() {
        if (INSTANCE != null) {
            throw new IllegalStateException("Use getInstance() to access singleton");
        }
    }

    public static AppSettings getInstance() {
        if (INSTANCE == null) {
            synchronized (AppSettings.class) {
                if (INSTANCE == null) {
                    INSTANCE = new AppSettings();
                }
            }
        }
        return INSTANCE;
    }

    private Object readResolve() throws ObjectStreamException {
        return getInstance();
    }

    public synchronized void loadFromFile(Path file) {
        try (InputStream in = Files.newInputStream(file)) {
            props.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }
}
