package com.firma.model;

import java.io.Serializable;

/**
 * Trida Employee reprezentuje jednoho pracovnika firmy.
 *
 * Serializable znamena, ze objekt muzeme ulozit do souboru.
 */
public class Employee implements Serializable {
    // Verze serializovane tridy. Pomaha pri nacitani starsich/novych dat.
    private static final long serialVersionUID = 1L;

    // Jedinecne ID pracovnika.
    private int id;
    // Krestni jmeno pracovnika.
    private String firstName;
    // Prijmeni pracovnika.
    private String lastName;
    // Pracovni pozice (napr. "Skladnik", "Vyvojar").
    private String position;
    // Kontakt (email nebo telefon).
    private String contact;

    // Prazdny konstruktor je potreba napr. pro serializaci.
    public Employee() {
    }

    // Hlavni konstruktor pro vytvoreni pracovnika se vsemi daty.
    public Employee(int id, String firstName, String lastName, String position, String contact) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.contact = contact;
    }

    // Vrati ID pracovnika.
    public int getId() {
        return id;
    }

    // Nastavi ID pracovnika.
    public void setId(int id) {
        this.id = id;
    }

    // Vrati krestni jmeno.
    public String getFirstName() {
        return firstName;
    }

    // Nastavi krestni jmeno.
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Vrati prijmeni.
    public String getLastName() {
        return lastName;
    }

    // Nastavi prijmeni.
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Vrati pozici.
    public String getPosition() {
        return position;
    }

    // Nastavi pozici.
    public void setPosition(String position) {
        this.position = position;
    }

    // Vrati kontakt.
    public String getContact() {
        return contact;
    }

    // Nastavi kontakt.
    public void setContact(String contact) {
        this.contact = contact;
    }

    // Textovy vypis objektu, ktery se hodi pri vypisech do konzole.
    @Override
    public String toString() {
        return "Employee{" +
            "id=" + id +
            ", firstName='" + firstName + '\'' +
            ", lastName='" + lastName + '\'' +
            ", position='" + position + '\'' +
            ", contact='" + contact + '\'' +
            '}';
    }
}
