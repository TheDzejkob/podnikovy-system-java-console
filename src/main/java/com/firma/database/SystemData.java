package com.firma.database;

import com.firma.model.AttendanceRecord;
import com.firma.model.Employee;
import com.firma.model.InventoryItem;
import com.firma.model.Project;
import com.firma.model.Task;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Centralni datovy kontejner cele aplikace.
 *
 * Uvnitr jsou vsechny Listy (zamestnanci, zasoby, projekty...) a pocitadla dalsich ID.
 * Tuto tridu ulozime najednou do souboru.
 */
public class SystemData implements Serializable {
    // Verze serializovane tridy.
    private static final long serialVersionUID = 1L;

    // Dalsi volne ID pro jednotlive typy entit.
    private int nextEmployeeId = 1;
    private int nextInventoryId = 1;
    private int nextProjectId = 1;
    private int nextTaskId = 1;
    private int nextAttendanceId = 1;

    // Listy obsahuji vsechna data aplikace v pameti.
    private List<Employee> employees = new ArrayList<>();
    private List<InventoryItem> inventoryItems = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();
    private List<Task> tasks = new ArrayList<>();
    private List<AttendanceRecord> attendanceRecords = new ArrayList<>();

    // Vrati dalsi ID pro zamestnance.
    public int getNextEmployeeId() {
        return nextEmployeeId;
    }

    // Nastavi dalsi ID pro zamestnance.
    public void setNextEmployeeId(int nextEmployeeId) {
        this.nextEmployeeId = nextEmployeeId;
    }

    // Vrati dalsi ID pro skladovou polozku.
    public int getNextInventoryId() {
        return nextInventoryId;
    }

    // Nastavi dalsi ID pro skladovou polozku.
    public void setNextInventoryId(int nextInventoryId) {
        this.nextInventoryId = nextInventoryId;
    }

    // Vrati dalsi ID pro projekt.
    public int getNextProjectId() {
        return nextProjectId;
    }

    // Nastavi dalsi ID pro projekt.
    public void setNextProjectId(int nextProjectId) {
        this.nextProjectId = nextProjectId;
    }

    // Vrati dalsi ID pro ukol.
    public int getNextTaskId() {
        return nextTaskId;
    }

    // Nastavi dalsi ID pro ukol.
    public void setNextTaskId(int nextTaskId) {
        this.nextTaskId = nextTaskId;
    }

    // Vrati dalsi ID pro zaznam dochazky.
    public int getNextAttendanceId() {
        return nextAttendanceId;
    }

    // Nastavi dalsi ID pro zaznam dochazky.
    public void setNextAttendanceId(int nextAttendanceId) {
        this.nextAttendanceId = nextAttendanceId;
    }

    // Vrati seznam zamestnancu.
    public List<Employee> getEmployees() {
        return employees;
    }

    // Nastavi seznam zamestnancu.
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    // Vrati seznam skladovych polozek.
    public List<InventoryItem> getInventoryItems() {
        return inventoryItems;
    }

    // Nastavi seznam skladovych polozek.
    public void setInventoryItems(List<InventoryItem> inventoryItems) {
        this.inventoryItems = inventoryItems;
    }

    // Vrati seznam projektu.
    public List<Project> getProjects() {
        return projects;
    }

    // Nastavi seznam projektu.
    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    // Vrati seznam ukolu.
    public List<Task> getTasks() {
        return tasks;
    }

    // Nastavi seznam ukolu.
    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    // Vrati seznam zaznamu dochazky.
    public List<AttendanceRecord> getAttendanceRecords() {
        return attendanceRecords;
    }

    // Nastavi seznam zaznamu dochazky.
    public void setAttendanceRecords(List<AttendanceRecord> attendanceRecords) {
        this.attendanceRecords = attendanceRecords;
    }
}
