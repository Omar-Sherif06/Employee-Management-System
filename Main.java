package GUI;

import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler();
        DepartmentManager departmentManager = new DepartmentManager(fileHandler);
        EmployeeManager employeeManager = new EmployeeManager(fileHandler);

        ArrayList<Departments> loadedDepartments = fileHandler.loadDepartments();
        if (loadedDepartments != null && !loadedDepartments.isEmpty()) {
            DepartmentManager.getAllDepartments().clear();
            for (Departments dept : loadedDepartments) {
                DepartmentManager.getAllDepartments().add(dept);
            }
        } else {
            departmentManager.initDefaultDepartments();
            fileHandler.saveDepartments(DepartmentManager.getAllDepartments());
        }

        ArrayList<Employee> loadedEmployees = fileHandler.loadEmployees();
        if (loadedEmployees != null && !loadedEmployees.isEmpty()) {
            for (Employee emp : loadedEmployees) {
                employeeManager.getAllEmployees().add(emp);
            }
        }

        SwingUtilities.invokeLater(() -> {
            new LoginPage(employeeManager, departmentManager);
            });
    }
}