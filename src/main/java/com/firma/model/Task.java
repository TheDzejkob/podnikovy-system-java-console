package com.firma.model;

import java.io.Serializable;

/**
 * Trida reprezentuje jeden ukol v ramci projektu.
 */
public class Task implements Serializable {
    // Verze serializovane tridy.
    private static final long serialVersionUID = 1L;

    // Jedinecne ID ukolu.
    private int id;
    // ID projektu, do ktereho ukol patri.
    private int projectId;
    // Strucny nazev ukolu.
    private String title;
    // Podrobnejsi popis ukolu.
    private String description;
    // ID prirazeneho pracovnika. Muze byt null, kdyz nikdo neni prirazen.
    private Integer assignedEmployeeId;
    // true = hotovo, false = rozpracovano.
    private boolean done;

    // Prazdny konstruktor pro serializaci.
    public Task() {
    }

    // Konstruktor pro vytvoreni noveho ukolu.
    public Task(int id, int projectId, String title, String description, Integer assignedEmployeeId) {
        this.id = id;
        this.projectId = projectId;
        this.title = title;
        this.description = description;
        this.assignedEmployeeId = assignedEmployeeId;
        this.done = false;
    }

    // Vrati ID ukolu.
    public int getId() {
        return id;
    }

    // Nastavi ID ukolu.
    public void setId(int id) {
        this.id = id;
    }

    // Vrati ID projektu.
    public int getProjectId() {
        return projectId;
    }

    // Nastavi ID projektu.
    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    // Vrati nazev ukolu.
    public String getTitle() {
        return title;
    }

    // Nastavi nazev ukolu.
    public void setTitle(String title) {
        this.title = title;
    }

    // Vrati popis ukolu.
    public String getDescription() {
        return description;
    }

    // Nastavi popis ukolu.
    public void setDescription(String description) {
        this.description = description;
    }

    // Vrati ID prirazeneho pracovnika (nebo null).
    public Integer getAssignedEmployeeId() {
        return assignedEmployeeId;
    }

    // Nastavi ID prirazeneho pracovnika.
    public void setAssignedEmployeeId(Integer assignedEmployeeId) {
        this.assignedEmployeeId = assignedEmployeeId;
    }

    // Vrati informaci, jestli je ukol hotovy.
    public boolean isDone() {
        return done;
    }

    // Nastavi stav hotovo/nehotovo.
    public void setDone(boolean done) {
        this.done = done;
    }

    // Textovy vypis ukolu.
    @Override
    public String toString() {
        return "Task{" +
            "id=" + id +
            ", projectId=" + projectId +
            ", title='" + title + '\'' +
            ", description='" + description + '\'' +
            ", assignedEmployeeId=" + assignedEmployeeId +
            ", done=" + done +
            '}';
    }
}
