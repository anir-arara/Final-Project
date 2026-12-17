package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StudentTest {

    private Department department = new Department("Computer Science");
    private Address address = new Address(5, "Main Street", "Montreal", Province.QC, "H4L3X9");

    private Student createStudent(String name) {
        return new Student(name, Gender.FEMALE, address, department);
    }

    @Test
    public void createsAStudentWithAnAutomaticIdAndATitleCaseName() {
        Student student = createStudent("ava harrington");
        assertTrue(student.getStudentId().matches("S\\d{6}"));
        assertEquals("Ava Harrington", student.getStudentName());
        assertEquals(0, student.getRegisteredCourses().size());
    }

    @Test
    public void increasesTheIdAutomatically() {
        assertNotEquals(createStudent("a b").getStudentId(), createStudent("c d").getStudentId());
    }

    @Test
    public void registersACourseOnBothSides() {
        Student student = createStudent("Ava Harrington");
        Course course = new Course("Programming", 3, department);
        course.addAssignment("Exam01", 100);

        assertTrue(student.registerCourse(course));
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    public void doesNotRegisterTheSameCourseTwice() {
        Student student = createStudent("Ava Harrington");
        Course course = new Course("Programming", 3, department);
        student.registerCourse(course);

        assertFalse(student.registerCourse(course));
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    public void dropsACourseOnBothSides() {
        Student student = createStudent("Ava Harrington");
        Student other = createStudent("Lucas Bennett");
        Course course = new Course("Programming", 3, department);
        course.addAssignment("Exam01", 100);
        student.registerCourse(course);
        other.registerCourse(course);

        assertTrue(student.dropCourse(course));
        assertEquals(0, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(other, course.getRegisteredStudents().get(0));
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertEquals(1, course.getFinalScores().size());
    }

    @Test
    public void doesNotDropACourseThatIsNotRegistered() {
        Student student = createStudent("Ava Harrington");
        Course course = new Course("Programming", 3, department);
        assertFalse(student.dropCourse(course));
    }

    @Test
    public void convertsToStrings() {
        Student student = createStudent("Ava Harrington");
        Course course = new Course("Programming", 3, department);
        student.registerCourse(course);

        String simple = student.toSimplifiedString();
        assertTrue(simple.contains(student.getStudentId()));
        assertTrue(simple.contains("Ava Harrington"));
        assertTrue(simple.contains("Computer Science"));

        String full = student.toString();
        assertTrue(full.contains("FEMALE"));
        assertTrue(full.contains("H4L3X9"));
        assertTrue(full.contains(course.getCourseId()));
        assertTrue(full.contains("Programming"));
    }

}
