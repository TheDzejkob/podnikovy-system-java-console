package com.firma.database;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Jednoducha vrstva pro nacitani a ukladani celeho objektu SystemData do souboru.
 */
public class FileDatabase {
    // Cesta k souboru, kde jsou ulozena data aplikace.
    private final Path filePath;

    // Pri vytvoreni objektu nastavime, kam se ma ukladat.
    public FileDatabase(Path filePath) {
        this.filePath = filePath;
    }

    /**
     * Nacte data ze souboru.
     *
     * synchronized = kdyby aplikace bezela z vice vlaken,
     * pristup do souboru bude postupne a bezpečne.
     */
    public synchronized SystemData load() {
        try {
            // Kdyz soubor neexistuje nebo je prazdny, vratime nove prazdne data.
            if (!Files.exists(filePath) || Files.size(filePath) == 0) {
                return new SystemData();
            }

            // ObjectInputStream precte serializovany Java objekt.
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath.toFile()))) {
                Object obj = in.readObject();
                if (obj instanceof SystemData) {
                    return (SystemData) obj;
                }
                // Kdyz v souboru neni ocekavany typ, zacneme s prazdnymi daty.
                return new SystemData();
            }
        } catch (IOException | ClassNotFoundException e) {
            // Pri chybe radsi vratime prazdna data, aby aplikace nespadla.
            return new SystemData();
        }
    }

    /**
     * Ulozi aktualni data do souboru.
     */
    public synchronized void save(SystemData data) {
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                // Vytvori cilovou slozku, pokud jeste neexistuje.
                Files.createDirectories(parent);
            }
            // ObjectOutputStream zapise serializovany Java objekt.
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath.toFile()))) {
                out.writeObject(data);
            }
        } catch (IOException e) {
            // RuntimeException je jednoducha forma predani chyby vys.
            throw new RuntimeException("Unable to save data", e);
        }
    }
}
