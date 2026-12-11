package GUI;

import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<Employee> employees;
    private FileHandler filehandler;

    public EmployeeManager(FileHandler filehandler) {
        this.employees = new ArrayList<>();
        this.filehandler = filehandler;
    }

    public ArrayList<Employee> getAllEmployees() {
        return employees;
    }

    public void setEmployees(ArrayList<Employee> loadedEmployees) {
        ArrayList<Employee> uniqueEmployees = new ArrayList<>();
        if (loadedEmployees != null) {
            for (Employee emp : loadedEmployees) {
                if (emp != null && EmployeeValidation.isValid(emp)
                        && !EmployeeValidation.isIDExists(emp.getId(), uniqueEmployees)) {
                    uniqueEmployees.add(emp);
                }
            }
        }
        this.employees = uniqueEmployees;
    }

    public boolean addEmployee(Employee emp) {
        if (!EmployeeValidation.isValid(emp) || EmployeeValidation.isIDExists(emp.getId(), employees)) {
            return false;
        }
        if (!DepartmentValidation.isNameExists(emp.getDepartment(), DepartmentManager.getAllDepartments()))
        {
            return false;
        }
        employees.add(emp);
        if (filehandler != null) {
            filehandler.saveEmployees(employees);
        }
        return true;
    }

    public boolean updateEmployee(int oldId, Employee updatedEmp) {
        if (!EmployeeValidation.isValid(updatedEmp)) {
            return false;
        }
        if (!DepartmentValidation.isNameExists(updatedEmp.getDepartment(), DepartmentManager.getAllDepartments())) {
            return false;
        }
        if (updatedEmp.getId() != oldId && EmployeeValidation.isIDExists(updatedEmp.getId(), employees)) {
            return false;
        }
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == oldId) {
                employees.set(i, updatedEmp);
                if (filehandler != null) {
                    filehandler.saveEmployees(employees);
                }
                return true;
            }
        }
        return false;
    }

    public boolean deleteEmployee(int id) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == id) {
                employees.remove(i);
                if (filehandler != null) {
                    filehandler.saveEmployees(employees);
                }
                return true;
            }
        }
        return false;
    }

    // returning one employee since every id is unique
    public Employee searchById(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    // returning array of employees because its possible that two employees
    // have same name "name isnt unique as the ID"
    public ArrayList<Employee> searchByName(String name) {
        ArrayList<Employee> result = new ArrayList<>();
        if (name == null || name.trim().isEmpty()) {
            return result;
        }
        String target = name.trim().toLowerCase();
        for (Employee emp : employees) {
            if (emp.getName() != null && emp.getName().toLowerCase().contains(target)) {
                result.add(emp);
            }
        }
        return result;
    }

    public ArrayList<Employee> searchByDepartment(String department, ArrayList<Departments> departments) {
        ArrayList<Employee> result = new ArrayList<>();
        if (department == null || department.trim().isEmpty()) {
            return result;
        }
        if (!DepartmentValidation.isNameExists(department, departments)) {
            return result;
        }
        String target = department.trim();
        for (Employee emp : employees) {
            if (emp.getDepartment() != null && emp.getDepartment().equalsIgnoreCase(target)) {
                result.add(emp);
            }
        }
        return result;
    }

    // ex: combining all IT department employees in a new ArrayList employees "filtering"
    public ArrayList<Employee> filterByDepartment(String department) {
        ArrayList<Employee> result = new ArrayList<>();
        if (department == null || department.trim().isEmpty()) {
            return result;
        }
        String target = department.trim();
        for (Employee emp : employees) {
            if (emp.getDepartment() != null && emp.getDepartment().equalsIgnoreCase(target)) {
                result.add(emp);
            }
        }
        return result;
    }
}