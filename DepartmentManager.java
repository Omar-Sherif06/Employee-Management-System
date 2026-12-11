package GUI;

import java.util.ArrayList;

public class DepartmentManager {

    private static ArrayList<Departments> departments = new ArrayList<>();
    private FileHandler filehandler;
    
    public DepartmentManager(FileHandler filehandler) {
        this.filehandler = filehandler;
    }

    public static ArrayList<Departments> getAllDepartments() {
        return departments;
    }

    public boolean addDepartment(Departments dept) {
        if(!DepartmentValidation.isValid(dept)) {
            return false;
        }
        if (DepartmentValidation.isIDExists(dept.getId(), departments)) {
            return false;
        }
        if (DepartmentValidation.isNameExists(dept.getName(), departments)) {
            return false;
        }
        departments.add(dept);
        if (filehandler != null) {
            filehandler.saveDepartments(departments);
        }
        return true;
    }

    public boolean updateDepartment(int oldId , Departments updatedDept , ArrayList<Employee> employees) {
        if(!DepartmentValidation.isValid(updatedDept)) {
            return false;
        }
        if (updatedDept.getId() != oldId && DepartmentValidation.isIDExists(updatedDept.getId(), departments)) {
            return false;
        }
        for(int i = 0; i < departments.size(); i++) {
            Departments curr_dept = departments.get(i);
            if (curr_dept.getId() == oldId) {
                String oldName = curr_dept.getName();
                String newName = updatedDept.getName().trim();
                if (!curr_dept.getName().equalsIgnoreCase(updatedDept.getName().trim())
                        && DepartmentValidation.isNameExists(updatedDept.getName(), departments)) {
                    return false;
                }
                updatedDept.setName(newName);
                departments.set(i, updatedDept);
                if (employees != null && oldName != null && !oldName.trim().equals(newName)) {
                    for (Employee emp : employees) {
                        if (emp != null && emp.getDepartment() != null && emp.getDepartment().trim().equalsIgnoreCase(oldName.trim())) {
                            emp.setDepartment(newName);
                        }
                    }
                    if (filehandler != null) {
                        filehandler.saveEmployees(employees);
                    }
                }
                if (filehandler != null) {
                    filehandler.saveDepartments(departments);
                }
                return true;
            }
        }
        return false;
    }

    public boolean deleteDepartment(int id, ArrayList<Employee> employees) {
        Departments targetDept = searchById(id);
        if (targetDept == null) {
            return false;
        }
        if (employees != null && targetDept.getName() != null) {
            String targetName = targetDept.getName().trim();
            for (Employee emp : employees) {
                if(emp != null && emp.getDepartment() != null && emp.getDepartment().trim().equalsIgnoreCase(targetName)) {
                    return false;
                }
            }
        }
        for (int i = 0; i < departments.size(); i++) {
            if (departments.get(i).getId() == id) {
                departments.remove(i);
                if (filehandler != null) {
                    filehandler.saveDepartments(departments);
                }
                return true;
            }
        }
        return false;
    }

    public Departments searchById(int id) {
        for (Departments dept : departments) {
            if (dept.getId() == id) {
                return dept;
            }
        }
        return null;
    }

    public void initDefaultDepartments() {
        if (departments.isEmpty()) {
            addDepartment(new Departments(1, "IT"));
            addDepartment(new Departments(2, "Human Resources"));
            addDepartment(new Departments(3, "Finance"));
            addDepartment(new Departments(4, "Marketing"));
            addDepartment(new Departments(5, "Sales"));
        }
    }

}
