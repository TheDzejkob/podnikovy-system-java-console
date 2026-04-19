package com.firma.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Trida reprezentuje projekt ve firme.
 */
public class Project implements Serializable {
    // Verze serializovane tridy.
    private static final long serialVersionUID = 1L;

    // Jedinecne ID projektu.
    private int id;
    // Nazev projektu.
    private String name;
    // Kratky popis projektu.
    private String description;
    // Seznam ID pracovniku, kteri jsou na projekt prirazeni.
    private List<Integer> employeeIds = new ArrayList<>();

    // Prazdny konstruktor pro serializaci.
    public Project() {
    }

    // Konstruktor pro rychle vytvoreni projektu.
    public Project(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // Vrati ID projektu.
    public int getId() {
        return id;
    }

    // Nastavi ID projektu.
    public void setId(int id) {
        this.id = id;
    }

    // Vrati nazev projektu.
    public String getName() {
        return name;
    }

    // Nastavi nazev projektu.
    public void setName(String name) {
        this.name = name;
    }

    // Vrati popis projektu.
    public String getDescription() {
        return description;
    }

    // Nastavi popis projektu.
    public void setDescription(String description) {
        this.description = description;
    }

    // Vrati seznam ID pracovniku v projektu.
    public List<Integer> getEmployeeIds() {
        return employeeIds;
    }

    // Nastavi cely seznam pracovniku v projektu.
    public void setEmployeeIds(List<Integer> employeeIds) {
        this.employeeIds = employeeIds;
    }

    // Textovy vypis projektu.
    @Override
    public String toString() {
        return "Project{" +
            "id=" + id +
            ", name='" + name + '\'' +
            ", description='" + description + '\'' +
            ", employeeIds=" + employeeIds +
            '}';
    }
}
