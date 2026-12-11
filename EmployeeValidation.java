package GUI;

import java.util.ArrayList;

public class EmployeeValidation {

    public static boolean isValid(Employee emp) {
        if (emp == null) {
            return false;
        }
        if (emp.getId() < 1) {
            return false;
        }
        if (emp.getName() == null || emp.getName().trim().isEmpty()) {
            return false;
        }
        if (emp.getAge() < 1) {
            return false;
        }
        if (emp.getDepartment() == null || emp.getDepartment().trim().isEmpty()) {
            return false;
        }
        if (emp.getPosition() == null || emp.getPosition().trim().isEmpty()) {
            return false;
        }
        if (emp instanceof Fulltime) {
            Fulltime ft = (Fulltime) emp;
            if (ft.getBasicSalary() < 0 || ft.getBonus() < 0) {
                return false;
            }
        }
        if (emp instanceof Parttime) {
            Parttime pt = (Parttime) emp;
            if (pt.getHours() < 0 || pt.getRate() < 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isIDExists(int id, ArrayList<Employee> employees) {
        for(Employee emp : employees) {
            if(emp.getId() == id) {
                return true;
            }
        }
        return false;
    }
}