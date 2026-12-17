package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DepartmentTest {
    @Test
    public void checksTheDepartmentName() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
        assertTrue(Department.isDepartmentNameValid("math"));
        assertFalse(Department.isDepartmentNameValid("Math 101"));
        assertFalse(Department.isDepartmentNameValid("Math!"));
        assertFalse(Department.isDepartmentNameValid(""));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    public void createsADepartmentWithAnAutomaticIdAndATitleCaseName() {
        Department department = new Department("computer science");
        assertEquals("Computer Science", department.getDepartmentName());
        assertTrue(department.getDepartmentId().matches("D\\d{2}"));
    }

    @Test
    public void increasesTheIdAutomatically() {
        Department first = new Department("Physics");
        Department second = new Department("Chemistry");
        assertNotEquals(first.getDepartmentId(), second.getDepartmentId());
    }

    @Test
    public void setsEverythingToNullWithAnInvalidName() {
        Department department = new Department("Math 101");
        assertNull(department.getDepartmentId());
        assertNull(department.getDepartmentName());
    }

    @Test
    public void setterOnlyAssignsAValidName() {
        Department department = new Department("Biology");
        department.setDepartmentName("B1ology");
        assertEquals("Biology", department.getDepartmentName());
        department.setDepartmentName("life sciences");
        assertEquals("Life Sciences", department.getDepartmentName());
    }
}
