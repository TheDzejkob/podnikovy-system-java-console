package com.firma.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Jeden zaznam dochazky pro konkretniho pracovnika a den.
 */
public class AttendanceRecord implements Serializable {
    // Verze serializovane tridy.
    private static final long serialVersionUID = 1L;

    // Jedinecne ID zaznamu dochazky.
    private int id;
    // ID pracovnika, ke kteremu zaznam patri.
    private int employeeId;
    // Datum dochazky.
    private LocalDate date;
    // true = pritomen, false = nepritomen.
    private boolean present;

    // Prazdny konstruktor kvuli serializaci.
    public AttendanceRecord() {
    }

    // Konstruktor pro rychle vytvoreni celeho zaznamu.
    public AttendanceRecord(int id, int employeeId, LocalDate date, boolean present) {
        this.id = id;
        this.employeeId = employeeId;
        this.date = date;
        this.present = present;
    }

    // Vrati ID zaznamu.
    public int getId() {
        return id;
    }

    // Nastavi ID zaznamu.
    public void setId(int id) {
        this.id = id;
    }

    // Vrati ID pracovnika.
    public int getEmployeeId() {
        return employeeId;
    }

    // Nastavi ID pracovnika.
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    // Vrati datum zaznamu.
    public LocalDate getDate() {
        return date;
    }

    // Nastavi datum zaznamu.
    public void setDate(LocalDate date) {
        this.date = date;
    }

    // Zjisti, jestli byl pracovnik pritomen.
    public boolean isPresent() {
        return present;
    }

    // Nastavi pritomnost.
    public void setPresent(boolean present) {
        this.present = present;
    }

    // Textovy vypis zaznamu.
    @Override
    public String toString() {
        return "AttendanceRecord{" +
            "id=" + id +
            ", employeeId=" + employeeId +
            ", date=" + date +
            ", present=" + present +
            '}';
    }
}
