package com.firma.database;

import com.firma.model.AttendanceRecord;
import com.firma.model.Employee;
import com.firma.model.InventoryItem;
import com.firma.model.Project;
import com.firma.model.Task;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SystemData implements Serializable {
    private static final long serialVersionUID = 1L;

    private int nextEmployeeId = 1;
    private int nextInventoryId = 1;
    private int nextProjectId = 1;
    private int nextTaskId = 1;
    private int nextAttendanceId = 1;

    private List<Employee> employees = new ArrayList<>();
    private List<InventoryItem> inventoryItems = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();
    private List<Task> tasks = new ArrayList<>();
    private List<AttendanceRecord> attendanceRecords = new ArrayList<>();

    public int getNextEmployeeId() {
        return nextEmployeeId;
    }

    public void setNextEmployeeId(int nextEmployeeId) {
        this.nextEmployeeId = nextEmployeeId;
    }

    public int getNextInventoryId() {
        return nextInventoryId;
    }

    public void setNextInventoryId(int nextInventoryId) {
        this.nextInventoryId = nextInventoryId;
    }

    public int getNextProjectId() {
        return nextProjectId;
    }

    public void setNextProjectId(int nextProjectId) {
        this.nextProjectId = nextProjectId;
    }

    public int getNextTaskId() {
        return nextTaskId;
    }

    public void setNextTaskId(int nextTaskId) {
        this.nextTaskId = nextTaskId;
    }

    public int getNextAttendanceId() {
        return nextAttendanceId;
    }

    public void setNextAttendanceId(int nextAttendanceId) {
        this.nextAttendanceId = nextAttendanceId;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<InventoryItem> getInventoryItems() {
        return inventoryItems;
    }

    public void setInventoryItems(List<InventoryItem> inventoryItems) {
        this.inventoryItems = inventoryItems;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public List<AttendanceRecord> getAttendanceRecords() {
        return attendanceRecords;
    }

    public void setAttendanceRecords(List<AttendanceRecord> attendanceRecords) {
        this.attendanceRecords = attendanceRecords;
    }
}
