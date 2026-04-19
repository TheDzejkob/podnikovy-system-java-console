package com.firma;

import com.firma.database.FileDatabase;
import com.firma.model.AttendanceRecord;
import com.firma.model.Employee;
import com.firma.model.InventoryItem;
import com.firma.model.Project;
import com.firma.model.Task;
import com.firma.service.SystemService;

import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Hlavni trida konzolove aplikace.
 *
 * Tady je uzivatelske menu a cteni vstupu z klavesnice.
 */
public class App {

    /**
     * Start programu.
     */
    public static void main(String[] args) {
        // Nastavime cestu k datovemu souboru.
        FileDatabase database = new FileDatabase(Paths.get("data/system-data.ser"));

        // Vytvorime service vrstvu, ktera drzi logiku cele aplikace.
        SystemService service = new SystemService(database);

        // Scanner cte text ze standardniho vstupu (klavesnice).
        Scanner scanner = new Scanner(System.in);

        // Ridici promenna hlavni smycky menu.
        boolean running = true;

        // Hlavni menu bezi, dokud uzivatel neda volbu 0.
        while (running) {
            System.out.println("\n=== PODNIKOVY SYSTEM ===");
            System.out.println("1. Evidence pracovniku");
            System.out.println("2. Sprava zasob");
            System.out.println("3. Projekty a ukoly");
            System.out.println("4. Dochazka");
            System.out.println("5. Reporty");
            System.out.println("0. Konec");
            int choice = readInt(scanner, "Vyber: ");

            // Podle volby spustime prislusne submenu.
            switch (choice) {
                case 1 -> employeeMenu(scanner, service);
                case 2 -> inventoryMenu(scanner, service);
                case 3 -> projectMenu(scanner, service);
                case 4 -> attendanceMenu(scanner, service);
                case 5 -> reportMenu(service);
                case 0 -> running = false;
                default -> System.out.println("Neplatna volba.");
            }
        }

        System.out.println("Aplikace ukoncena.");
    }

    /**
     * Submenu pro evidenci pracovniku.
     */
    private static void employeeMenu(Scanner scanner, SystemService service) {
        System.out.println("\n--- Evidence pracovniku ---");
        System.out.println("1. Pridat");
        System.out.println("2. Vypsat");
        System.out.println("3. Upravit");
        System.out.println("4. Smazat");
        int choice = readInt(scanner, "Vyber: ");

        switch (choice) {
            case 1 -> {
                String firstName = readLine(scanner, "Jmeno: ");
                String lastName = readLine(scanner, "Prijmeni: ");
                String position = readLine(scanner, "Pozice: ");
                String contact = readLine(scanner, "Kontakt: ");
                Employee employee = service.addEmployee(firstName, lastName, position, contact);
                System.out.println("Pridan pracovnik ID=" + employee.getId());
            }
            case 2 -> printList(service.getEmployees());
            case 3 -> {
                int id = readInt(scanner, "ID: ");
                String firstName = readLine(scanner, "Nove jmeno: ");
                String lastName = readLine(scanner, "Nove prijmeni: ");
                String position = readLine(scanner, "Nova pozice: ");
                String contact = readLine(scanner, "Novy kontakt: ");
                boolean ok = service.updateEmployee(id, firstName, lastName, position, contact);
                System.out.println(ok ? "Upraveno." : "Pracovnik nenalezen.");
            }
            case 4 -> {
                int id = readInt(scanner, "ID: ");
                boolean ok = service.deleteEmployee(id);
                System.out.println(ok ? "Smazano." : "Pracovnik nenalezen.");
            }
            default -> System.out.println("Neplatna volba.");
        }
    }

    /**
     * Submenu pro spravu skladovych polozek.
     */
    private static void inventoryMenu(Scanner scanner, SystemService service) {
        System.out.println("\n--- Sprava zasob ---");
        System.out.println("1. Pridat");
        System.out.println("2. Vypsat");
        System.out.println("3. Upravit");
        System.out.println("4. Smazat");
        int choice = readInt(scanner, "Vyber: ");

        switch (choice) {
            case 1 -> {
                String name = readLine(scanner, "Nazev: ");
                String code = readLine(scanner, "Kod: ");
                int quantity = readInt(scanner, "Mnozstvi: ");
                String location = readLine(scanner, "Umisteni: ");
                double price = readDouble(scanner, "Cena: ");
                InventoryItem item = service.addInventoryItem(name, code, quantity, location, price);
                System.out.println("Pridana polozka ID=" + item.getId());
            }
            case 2 -> printList(service.getInventoryItems());
            case 3 -> {
                int id = readInt(scanner, "ID: ");
                String name = readLine(scanner, "Novy nazev: ");
                String code = readLine(scanner, "Novy kod: ");
                int quantity = readInt(scanner, "Nove mnozstvi: ");
                String location = readLine(scanner, "Nove umisteni: ");
                double price = readDouble(scanner, "Nova cena: ");
                boolean ok = service.updateInventoryItem(id, name, code, quantity, location, price);
                System.out.println(ok ? "Upraveno." : "Polozka nenalezena.");
            }
            case 4 -> {
                int id = readInt(scanner, "ID: ");
                boolean ok = service.deleteInventoryItem(id);
                System.out.println(ok ? "Smazano." : "Polozka nenalezena.");
            }
            default -> System.out.println("Neplatna volba.");
        }
    }

    /**
     * Submenu pro projekty a ukoly.
     */
    private static void projectMenu(Scanner scanner, SystemService service) {
        System.out.println("\n--- Projekty a ukoly ---");
        System.out.println("1. Pridat projekt");
        System.out.println("2. Vypsat projekty");
        System.out.println("3. Upravit projekt");
        System.out.println("4. Smazat projekt");
        System.out.println("5. Priradit pracovnika do projektu");
        System.out.println("6. Pridat ukol");
        System.out.println("7. Vypsat ukoly projektu");
        System.out.println("8. Oznacit ukol jako hotovy");
        System.out.println("9. Smazat ukol");
        int choice = readInt(scanner, "Vyber: ");

        switch (choice) {
            case 1 -> {
                String name = readLine(scanner, "Nazev projektu: ");
                String description = readLine(scanner, "Popis: ");
                Project project = service.addProject(name, description);
                System.out.println("Pridan projekt ID=" + project.getId());
            }
            case 2 -> printList(service.getProjects());
            case 3 -> {
                int id = readInt(scanner, "ID projektu: ");
                String name = readLine(scanner, "Novy nazev: ");
                String description = readLine(scanner, "Novy popis: ");
                boolean ok = service.updateProject(id, name, description);
                System.out.println(ok ? "Upraveno." : "Projekt nenalezen.");
            }
            case 4 -> {
                int id = readInt(scanner, "ID projektu: ");
                boolean ok = service.deleteProject(id);
                System.out.println(ok ? "Smazano." : "Projekt nenalezen.");
            }
            case 5 -> {
                int projectId = readInt(scanner, "ID projektu: ");
                int employeeId = readInt(scanner, "ID pracovnika: ");
                boolean ok = service.assignEmployeeToProject(projectId, employeeId);
                System.out.println(ok ? "Prirazeno." : "Projekt nebo pracovnik nenalezen.");
            }
            case 6 -> {
                int projectId = readInt(scanner, "ID projektu: ");
                String title = readLine(scanner, "Nazev ukolu: ");
                String description = readLine(scanner, "Popis ukolu: ");
                int assigned = readInt(scanner, "ID pracovnika (0 = neprirazeno): ");
                Integer assignedEmployeeId = assigned == 0 ? null : assigned;
                Task task = service.addTask(projectId, title, description, assignedEmployeeId);
                System.out.println(task != null ? "Ukol pridan ID=" + task.getId() : "Projekt nebo pracovnik nenalezen.");
            }
            case 7 -> {
                int projectId = readInt(scanner, "ID projektu: ");
                printList(service.getTasksForProject(projectId));
            }
            case 8 -> {
                int taskId = readInt(scanner, "ID ukolu: ");
                boolean ok = service.markTaskDone(taskId, true);
                System.out.println(ok ? "Ukol oznacen jako hotovy." : "Ukol nenalezen.");
            }
            case 9 -> {
                int taskId = readInt(scanner, "ID ukolu: ");
                boolean ok = service.deleteTask(taskId);
                System.out.println(ok ? "Smazano." : "Ukol nenalezen.");
            }
            default -> System.out.println("Neplatna volba.");
        }
    }

    /**
     * Submenu pro dochazku.
     */
    private static void attendanceMenu(Scanner scanner, SystemService service) {
        System.out.println("\n--- Dochazka ---");
        System.out.println("1. Zapsat dochazku");
        System.out.println("2. Vypsat dochazku");
        int choice = readInt(scanner, "Vyber: ");

        switch (choice) {
            case 1 -> {
                int employeeId = readInt(scanner, "ID pracovnika: ");
                LocalDate date = readDate(scanner, "Datum (YYYY-MM-DD): ");
                int present = readInt(scanner, "Pritomen? (1 ano / 0 ne): ");
                AttendanceRecord record = service.addAttendance(employeeId, date, present == 1);
                System.out.println(record != null ? "Dochazka zapsana." : "Pracovnik nenalezen.");
            }
            case 2 -> printList(service.getAttendanceRecords());
            default -> System.out.println("Neplatna volba.");
        }
    }

    /**
     * Jednoduche textove reporty (male "grafy").
     */
    private static void reportMenu(SystemService service) {
        System.out.println("\n--- Reporty ---");
        System.out.println("Pocty pracovniku podle pozice:");
        List<String> positionCounts = service.getEmployeeCountByPosition();
        for (String row : positionCounts) {
            String[] parts = row.split(":");
            String position = parts[0].trim();
            int count = Integer.parseInt(parts[1].trim());

            // Vykreslime # tolikrat, kolik je lidi na pozici.
            System.out.println(position + " " + "#".repeat(Math.max(0, count)) + " (" + count + ")");
        }

        System.out.println("\nPolozky s nizkym stavem (< 5):");
        printList(service.getLowStockItems(5));

        System.out.println("\nSouhrn projektu:");
        for (Project project : service.getProjects()) {
            int taskCount = service.getTasksForProject(project.getId()).size();
            int members = project.getEmployeeIds().size();
            System.out.println("Projekt " + project.getId() + " - " + project.getName() +
                ": pracovnici=" + members + ", ukoly=" + taskCount);
        }
    }

    /**
     * Univerzalni vypis Listu do konzole.
     */
    private static void printList(List<?> list) {
        if (list.isEmpty()) {
            System.out.println("Zadne zaznamy.");
            return;
        }

        for (Object item : list) {
            System.out.println(item);
        }
    }

    /**
     * Bezpecne cteni celeho cisla.
     * Kdyz uzivatel zada neco spatne, pta se to znovu.
     */
    private static int readInt(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String value = scanner.nextLine();
            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Zadej cele cislo.");
            }
        }
    }

    /**
     * Bezpecne cteni desetinneho cisla.
     */
    private static double readDouble(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String value = scanner.nextLine();
            try {
                return Double.parseDouble(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Zadej cislo.");
            }
        }
    }

    /**
     * Nacte textovy retezec a oreze mezery na zacatku a konci.
     */
    private static String readLine(Scanner scanner, String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    /**
     * Bezpecne cteni data ve formatu YYYY-MM-DD.
     */
    private static LocalDate readDate(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String value = scanner.nextLine().trim();
            try {
                return LocalDate.parse(value);
            } catch (DateTimeParseException e) {
                System.out.println("Spatny format datumu.");
            }
        }
    }
}
