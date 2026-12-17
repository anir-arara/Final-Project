package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CourseTest {

    private Department department = new Department("Computer Science");
    private Address address = new Address(5, "Main Street", "Montreal", Province.QC, "H4L3X9");

    private Student createStudent(String name) {
        return new Student(name, Gender.MALE, address, department);
    }

    @Test
    public void createsACourseWithAnAutomaticId() {
        Course course = new Course("programming 1", 3, department);
        assertTrue(course.getCourseId().matches("C-" + department.getDepartmentId() + "-\\d{2}"));
        assertEquals("Programming 1", course.getCourseName());
        assertEquals(3, course.getCredits());
    }

    @Test
    public void checksTheSumOfTheAssignmentWeights() {
        Course course = new Course("Programming", 3, department);
        assertFalse(course.isAssignmentWeightValid());
        course.addAssignment("Assignment01", 60);
        assertFalse(course.isAssignmentWeightValid());
        course.addAssignment("Exam01", 40);
        assertTrue(course.isAssignmentWeightValid());
        course.addAssignment("Exam02", 10);
        assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    public void addsAnAssignmentWithANullScoreForEveryStudent() {
        Course course = new Course("Programming", 3, department);
        createStudent("Ethan Collins").registerCourse(course);
        createStudent("Lucas Bennett").registerCourse(course);

        assertTrue(course.addAssignment("Exam01", 100));
        assertEquals(2, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    public void registersAStudentOnlyOnce() {
        Course course = new Course("Programming", 3, department);
        course.addAssignment("Exam01", 100);
        Student student = createStudent("Ethan Collins");

        assertTrue(course.registerStudent(student));
        assertFalse(course.registerStudent(student));
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(1, course.getFinalScores().size());
    }

    @Test
    public void removesAStudentWithTheScoresOfThatStudent() {
        Course course = new Course("Programming", 3, department);
        course.addAssignment("Exam01", 100);
        Student first = createStudent("Ethan Collins");
        Student second = createStudent("Lucas Bennett");
        course.registerStudent(first);
        course.registerStudent(second);
        course.getAssignments().get(0).getScores().set(0, 50);
        course.getAssignments().get(0).getScores().set(1, 70);

        assertTrue(course.removeStudent(first));
        assertFalse(course.removeStudent(first));
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(70, course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    public void calculatesTheWeightedAverageOfEveryStudent() {
        Course course = new Course("Programming", 3, department);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);
        createStudent("Ethan Collins").registerCourse(course);
        createStudent("Lucas Bennett").registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 100);
        course.getAssignments().get(1).getScores().set(0, 50);
        course.getAssignments().get(0).getScores().set(1, 80);
        course.getAssignments().get(1).getScores().set(1, 90);

        assertArrayEquals(new int[] {70, 86}, course.calcStudentsAverage());
    }


    @Test
    public void convertsToStrings() {
        Course course = new Course("Programming", 3, department);
        course.addAssignment("Exam01", 100);
        Student student = createStudent("Ethan Collins");
        student.registerCourse(course);

        String simple = course.toSimplifiedString();
        assertTrue(simple.contains(course.getCourseId()));
        assertTrue(simple.contains("Programming"));
        assertTrue(simple.contains("Computer Science"));

        String full = course.toString();
        assertTrue(full.contains("Exam01"));
        assertTrue(full.contains(student.getStudentId()));
        assertTrue(full.contains("Assignment weights valid: true"));
    }

}
