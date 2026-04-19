package com.firma.service;

import com.firma.database.FileDatabase;
import com.firma.database.SystemData;
import com.firma.model.AttendanceRecord;
import com.firma.model.Employee;
import com.firma.model.InventoryItem;
import com.firma.model.Project;
import com.firma.model.Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * SystemService je hlavni "mozkovna" aplikace.
 *
 * Tady je business logika:
 * - pridavani, editace, mazani dat
 * - jednoduche kontroly (napr. jestli existuje projekt nebo pracovnik)
 * - ukladani do souboru po kazde zmene
 */
public class SystemService {
    // Trida, ktera umi nacitat/ukladat data do souboru.
    private final FileDatabase fileDatabase;

    // Objekt s celym stavem aplikace v pameti.
    private final SystemData data;

    /**
     * Pri startu service nacteme data ze souboru do pameti.
     */
    public SystemService(FileDatabase fileDatabase) {
        this.fileDatabase = fileDatabase;
        this.data = fileDatabase.load();
    }

    /**
     * Mala pomocna metoda: ulozi aktualni data do souboru.
     */
    private void save() {
        fileDatabase.save(data);
    }

    /**
     * Vytvori noveho pracovnika.
     */
    public Employee addEmployee(String firstName, String lastName, String position, String contact) {
        // Pouzijeme aktualni volne ID.
        Employee employee = new Employee(
            data.getNextEmployeeId(),
            firstName,
            lastName,
            position,
            contact
        );

        // Posuneme pocitadlo dalsiho ID.
        data.setNextEmployeeId(data.getNextEmployeeId() + 1);

        // Pridame do seznamu a ulozime.
        data.getEmployees().add(employee);
        save();
        return employee;
    }

    /**
     * Vrati vsechny pracovniky serazene podle ID.
     */
    public List<Employee> getEmployees() {
        return data.getEmployees().stream()
            .sorted(Comparator.comparingInt(Employee::getId))
            .collect(Collectors.toList());
    }

    /**
     * Upravi pracovnika podle ID.
     * Vraci true pokud se podarilo najit a upravit, jinak false.
     */
    public boolean updateEmployee(int id, String firstName, String lastName, String position, String contact) {
        Optional<Employee> found = data.getEmployees().stream()
            .filter(e -> e.getId() == id)
            .findFirst();

        if (found.isEmpty()) {
            return false;
        }

        Employee employee = found.get();
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setPosition(position);
        employee.setContact(contact);
        save();
        return true;
    }

    /**
     * Smaze pracovnika podle ID.
     *
     * Dulezite: cistime i navazane veci, aby nezustaly "visici" odkazy:
     * - dochazka pracovnika
     * - prirazeni v projektech
     * - prirazeni na ukolech
     */
    public boolean deleteEmployee(int id) {
        boolean removed = data.getEmployees().removeIf(e -> e.getId() == id);
        if (!removed) {
            return false;
        }

        // Smazeme dochazku tohoto pracovnika.
        data.getAttendanceRecords().removeIf(r -> r.getEmployeeId() == id);

        // Odebereme pracovnika z projektu.
        for (Project project : data.getProjects()) {
            project.getEmployeeIds().removeIf(empId -> empId == id);
        }

        // U ukolu odpojime prirazeni (nastavime null).
        for (Task task : data.getTasks()) {
            if (task.getAssignedEmployeeId() != null && task.getAssignedEmployeeId() == id) {
                task.setAssignedEmployeeId(null);
            }
        }

        save();
        return true;
    }

    /**
     * Prida skladovou polozku.
     */
    public InventoryItem addInventoryItem(String name, String code, int quantity, String location, double price) {
        InventoryItem item = new InventoryItem(
            data.getNextInventoryId(),
            name,
            code,
            quantity,
            location,
            price
        );
        data.setNextInventoryId(data.getNextInventoryId() + 1);
        data.getInventoryItems().add(item);
        save();
        return item;
    }

    /**
     * Vrati vsechny skladove polozky serazene podle ID.
     */
    public List<InventoryItem> getInventoryItems() {
        return data.getInventoryItems().stream()
            .sorted(Comparator.comparingInt(InventoryItem::getId))
            .collect(Collectors.toList());
    }

    /**
     * Upravi skladovou polozku podle ID.
     */
    public boolean updateInventoryItem(int id, String name, String code, int quantity, String location, double price) {
        Optional<InventoryItem> found = data.getInventoryItems().stream()
            .filter(i -> i.getId() == id)
            .findFirst();

        if (found.isEmpty()) {
            return false;
        }

        InventoryItem item = found.get();
        item.setName(name);
        item.setCode(code);
        item.setQuantity(quantity);
        item.setLocation(location);
        item.setPrice(price);
        save();
        return true;
    }

    /**
     * Smaze skladovou polozku podle ID.
     */
    public boolean deleteInventoryItem(int id) {
        boolean removed = data.getInventoryItems().removeIf(i -> i.getId() == id);
        if (removed) {
            save();
        }
        return removed;
    }

    /**
     * Prida novy projekt.
     */
    public Project addProject(String name, String description) {
        Project project = new Project(data.getNextProjectId(), name, description);
        data.setNextProjectId(data.getNextProjectId() + 1);
        data.getProjects().add(project);
        save();
        return project;
    }

    /**
     * Vrati seznam projektu serazeny podle ID.
     */
    public List<Project> getProjects() {
        return data.getProjects().stream()
            .sorted(Comparator.comparingInt(Project::getId))
            .collect(Collectors.toList());
    }

    /**
     * Upravi projekt podle ID.
     */
    public boolean updateProject(int id, String name, String description) {
        Optional<Project> found = data.getProjects().stream()
            .filter(p -> p.getId() == id)
            .findFirst();

        if (found.isEmpty()) {
            return false;
        }

        Project project = found.get();
        project.setName(name);
        project.setDescription(description);
        save();
        return true;
    }

    /**
     * Smaze projekt a vsechny jeho ukoly.
     */
    public boolean deleteProject(int id) {
        boolean removed = data.getProjects().removeIf(p -> p.getId() == id);
        if (!removed) {
            return false;
        }

        // Kdyz projekt zmizi, jeho ukoly uz nedavaji smysl.
        data.getTasks().removeIf(t -> t.getProjectId() == id);
        save();
        return true;
    }

    /**
     * Priradi pracovnika do projektu.
     */
    public boolean assignEmployeeToProject(int projectId, int employeeId) {
        Optional<Project> projectOpt = data.getProjects().stream()
            .filter(p -> p.getId() == projectId)
            .findFirst();
        Optional<Employee> employeeOpt = data.getEmployees().stream()
            .filter(e -> e.getId() == employeeId)
            .findFirst();

        // Musi existovat projekt i pracovnik.
        if (projectOpt.isEmpty() || employeeOpt.isEmpty()) {
            return false;
        }

        Project project = projectOpt.get();

        // Nepridavame duplicitni prirazeni.
        if (!project.getEmployeeIds().contains(employeeId)) {
            project.getEmployeeIds().add(employeeId);
            save();
        }
        return true;
    }

    /**
     * Prida ukol do projektu, volitelne i s prirazenym pracovnikem.
     */
    public Task addTask(int projectId, String title, String description, Integer assignedEmployeeId) {
        // Bez existujiciho projektu nelze ukol vytvorit.
        boolean projectExists = data.getProjects().stream().anyMatch(p -> p.getId() == projectId);
        if (!projectExists) {
            return null;
        }

        // Pokud je zadany pracovnik, musi take existovat.
        if (assignedEmployeeId != null) {
            boolean employeeExists = data.getEmployees().stream().anyMatch(e -> e.getId() == assignedEmployeeId);
            if (!employeeExists) {
                return null;
            }
        }

        Task task = new Task(data.getNextTaskId(), projectId, title, description, assignedEmployeeId);
        data.setNextTaskId(data.getNextTaskId() + 1);
        data.getTasks().add(task);
        save();
        return task;
    }

    /**
     * Vrati ukoly jen pro jeden projekt.
     */
    public List<Task> getTasksForProject(int projectId) {
        return data.getTasks().stream()
            .filter(t -> t.getProjectId() == projectId)
            .sorted(Comparator.comparingInt(Task::getId))
            .collect(Collectors.toList());
    }

    /**
     * Vrati vsechny ukoly bez filtru.
     */
    public List<Task> getAllTasks() {
        return data.getTasks().stream()
            .sorted(Comparator.comparingInt(Task::getId))
            .collect(Collectors.toList());
    }

    /**
     * Oznaci ukol jako hotovy/nehotovy.
     */
    public boolean markTaskDone(int taskId, boolean done) {
        Optional<Task> found = data.getTasks().stream()
            .filter(t -> t.getId() == taskId)
            .findFirst();

        if (found.isEmpty()) {
            return false;
        }

        found.get().setDone(done);
        save();
        return true;
    }

    /**
     * Smaze ukol podle ID.
     */
    public boolean deleteTask(int taskId) {
        boolean removed = data.getTasks().removeIf(t -> t.getId() == taskId);
        if (removed) {
            save();
        }
        return removed;
    }

    /**
     * Prida zaznam dochazky.
     */
    public AttendanceRecord addAttendance(int employeeId, LocalDate date, boolean present) {
        boolean employeeExists = data.getEmployees().stream().anyMatch(e -> e.getId() == employeeId);
        if (!employeeExists) {
            return null;
        }

        AttendanceRecord record = new AttendanceRecord(data.getNextAttendanceId(), employeeId, date, present);
        data.setNextAttendanceId(data.getNextAttendanceId() + 1);
        data.getAttendanceRecords().add(record);
        save();
        return record;
    }

    /**
     * Vrati vsechny zaznamy dochazky.
     */
    public List<AttendanceRecord> getAttendanceRecords() {
        return data.getAttendanceRecords().stream()
            .sorted(Comparator.comparingInt(AttendanceRecord::getId))
            .collect(Collectors.toList());
    }

    /**
     * Vrati jen polozky, ktere maji nizky stav.
     */
    public List<InventoryItem> getLowStockItems(int threshold) {
        return data.getInventoryItems().stream()
            .filter(i -> i.getQuantity() < threshold)
            .sorted(Comparator.comparingInt(InventoryItem::getQuantity))
            .collect(Collectors.toList());
    }

    /**
     * Vytvori jednoduche textove statistiky: "pozice: pocet".
     */
    public List<String> getEmployeeCountByPosition() {
        List<String> result = new ArrayList<>();
        data.getEmployees().stream()
            .collect(Collectors.groupingBy(Employee::getPosition, Collectors.counting()))
            .forEach((position, count) -> result.add(position + ": " + count));
        return result;
    }
}
