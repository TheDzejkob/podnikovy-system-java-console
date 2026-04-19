package com.firma.model;

import java.io.Serializable;

/**
 * Reprezentuje jednu skladovou polozku.
 */
public class InventoryItem implements Serializable {
    // Verze serializovane tridy.
    private static final long serialVersionUID = 1L;

    // Jedinecne ID polozky.
    private int id;
    // Nazev polozky.
    private String name;
    // Unikatni kod polozky.
    private String code;
    // Kolik kusu je na sklade.
    private int quantity;
    // Kde je polozka fyzicky ulozena.
    private String location;
    // Cena za kus.
    private double price;

    // Prazdny konstruktor pro serializaci.
    public InventoryItem() {
    }

    // Konstruktor, ktery vyplni vsechny dulezite hodnoty.
    public InventoryItem(int id, String name, String code, int quantity, String location, double price) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.quantity = quantity;
        this.location = location;
        this.price = price;
    }

    // Vrati ID polozky.
    public int getId() {
        return id;
    }

    // Nastavi ID polozky.
    public void setId(int id) {
        this.id = id;
    }

    // Vrati nazev polozky.
    public String getName() {
        return name;
    }

    // Nastavi nazev polozky.
    public void setName(String name) {
        this.name = name;
    }

    // Vrati kod polozky.
    public String getCode() {
        return code;
    }

    // Nastavi kod polozky.
    public void setCode(String code) {
        this.code = code;
    }

    // Vrati mnozstvi.
    public int getQuantity() {
        return quantity;
    }

    // Nastavi mnozstvi.
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Vrati lokaci skladovani.
    public String getLocation() {
        return location;
    }

    // Nastavi lokaci skladovani.
    public void setLocation(String location) {
        this.location = location;
    }

    // Vrati cenu.
    public double getPrice() {
        return price;
    }

    // Nastavi cenu.
    public void setPrice(double price) {
        this.price = price;
    }

    // Textovy vypis polozky.
    @Override
    public String toString() {
        return "InventoryItem{" +
            "id=" + id +
            ", name='" + name + '\'' +
            ", code='" + code + '\'' +
            ", quantity=" + quantity +
            ", location='" + location + '\'' +
            ", price=" + price +
            '}';
    }
}
