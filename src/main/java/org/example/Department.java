package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.example.util.Util;

@Getter
@ToString
@EqualsAndHashCode
public class Department {

    private static int nextId = 1;

    private String departmentId;
    private String departmentName;

    /**
     * checks if a department name is valid, it should only contain letters or spaces
     * @param departmentName the name to check
     * @return true if the name is valid, false otherwise
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.length() == 0) {
            return false;
        }
        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     * creates a department, if the department name is invalid, everything is set to null (and the id is not used)
     * @param departmentName the name of the department, it is converted to title case
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * only a valid name is assigned to the field
     * @param departmentName the new name, ignored if it is invalid
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
