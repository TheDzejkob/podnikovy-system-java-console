package com.firma.model;

import java.io.Serializable;
import java.time.LocalDate;

public class AttendanceRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int employeeId;
    private LocalDate date;
    private boolean present;

    public AttendanceRecord() {
    }

    public AttendanceRecord(int id, int employeeId, LocalDate date, boolean present) {
        this.id = id;
        this.employeeId = employeeId;
        this.date = date;
        this.present = present;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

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
