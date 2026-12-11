package GUI;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class FileHandler {

    private String EMPLOYEES_FILE = "employees.txt";
    private String DEPARTMENTS_FILE = "departments.txt";

    public FileHandler() {
    }

    public void saveDepartments(ArrayList<Departments> departments) {
        if (departments == null) {
            return;
        }
        ArrayList<Departments> sorted = new ArrayList<>(departments);
        sorted.sort(Comparator.comparingInt(Departments::getId));
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DEPARTMENTS_FILE))) {
            for (Departments dept : sorted) {
                if (dept != null) {
                    writer.write(dept.getId() + "|" + dept.getName());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving departments: " + e.getMessage());
        }
    }

    public ArrayList<Departments> loadDepartments() {
        ArrayList<Departments> departments = new ArrayList<>();
        File file = new File(DEPARTMENTS_FILE);
        if (!file.exists()) {
            return departments;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length >= 2) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    departments.add(new Departments(id, name));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading departments: " + e.getMessage());
        }
        return departments;
    }

    public void saveEmployees(ArrayList<Employee> employees) {
        if (employees == null) {
            return;
        }
        ArrayList<Employee> sorted = new ArrayList<>(employees);
        sorted.sort(Comparator.comparingInt(Employee::getId));
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(EMPLOYEES_FILE))) {
            for (Employee emp : sorted) {
                if (emp == null) {
                    continue;
                }
                if (emp instanceof Fulltime) {
                    Fulltime ft = (Fulltime) emp;
                    writer.write("FULLTIME|" + ft.getId() + "|" + ft.getName() + "|" + ft.getAge() + "|"
                            + ft.getDepartment() + "|" + ft.getPosition() + "|" + ft.getBasicSalary() + "|"
                            + ft.getBonus());
                    writer.newLine();
                } else if (emp instanceof Parttime) {
                    Parttime pt = (Parttime) emp;
                    writer.write("PARTTIME|" + pt.getId() + "|" + pt.getName() + "|" + pt.getAge() + "|"
                            + pt.getDepartment() + "|" + pt.getPosition() + "|" + pt.getHours() + "|"
                            + pt.getRate());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving employees: " + e.getMessage());
        }
    }

    public ArrayList<Employee> loadEmployees() {
        ArrayList<Employee> employees = new ArrayList<>();
        File file = new File(EMPLOYEES_FILE);
        if (!file.exists()) {
            return employees;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length < 8) { // TYPE|id|name|age|department|position|field6|field7 all must be satisfied
                    continue;
                }
                // Field 6,7: if fulltime --> basicSalary,bonus
                // Field 6,7: if parttime --> hours,rate
                String type = parts[0].trim();
                int id = Integer.parseInt(parts[1].trim());
                String name = parts[2].trim();
                int age = Integer.parseInt(parts[3].trim());
                String department = parts[4].trim();
                String position = parts[5].trim();
                if (type.equalsIgnoreCase("FULLTIME")) {
                    double basicSalary = Double.parseDouble(parts[6].trim());
                    double bonus = Double.parseDouble(parts[7].trim());
                    employees.add(new Fulltime(id, name, age, department, position, bonus, basicSalary));
                } else if (type.equalsIgnoreCase("PARTTIME")) {
                    double hours = Double.parseDouble(parts[6].trim());
                    double rate = Double.parseDouble(parts[7].trim());
                    employees.add(new Parttime(id, name, age, department, position, hours, rate));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading employees: " + e.getMessage());
        }
        return employees;
    }
}