package GUI;

import java.util.ArrayList;

public class DepartmentValidation {

    public static boolean isValid(Departments dept) {
        if (dept == null) {
            return false;
        }
        if (dept.getId() <= 0) {
            return false;
        }
        if (dept.getName() == null || dept.getName().trim().isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean isIDExists(int id, ArrayList<Departments> departments) {
        for (Departments dept : departments) {
            if (dept.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNameExists(String name, ArrayList<Departments> departments) {
        for (Departments dept : departments) {
            if (dept.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }
        return false;
    }
}