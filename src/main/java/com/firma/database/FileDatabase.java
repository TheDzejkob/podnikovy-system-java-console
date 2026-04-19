package com.firma.database;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileDatabase {
    private final Path filePath;

    public FileDatabase(Path filePath) {
        this.filePath = filePath;
    }

    public synchronized SystemData load() {
        try {
            if (!Files.exists(filePath) || Files.size(filePath) == 0) {
                return new SystemData();
            }

            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath.toFile()))) {
                Object obj = in.readObject();
                if (obj instanceof SystemData) {
                    return (SystemData) obj;
                }
                return new SystemData();
            }
        } catch (IOException | ClassNotFoundException e) {
            return new SystemData();
        }
    }

    public synchronized void save(SystemData data) {
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath.toFile()))) {
                out.writeObject(data);
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to save data", e);
        }
    }
}
