package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AssignmentTest {
    @Test
    public void createsAnAssignmentWithAnAutomaticId() {
        Assignment assignment = new Assignment("Exam01", 30);
        assertTrue(assignment.getAssignmentId().matches("A\\d{2}"));
        assertEquals("Exam01", assignment.getAssignmentName());
        assertEquals(30, assignment.getWeight());
        assertEquals(0, assignment.getScores().size());
    }

    @Test
    public void calculatesTheAverage() {
        Assignment assignment = new Assignment("Exam01", 30);
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);
        assertEquals(90, assignment.calcAssignmentAvg());
    }

    @Test
    public void ignoresNullScoresInTheAverage() {
        Assignment assignment = new Assignment("Exam01", 30);
        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assertEquals(80, assignment.calcAssignmentAvg());
    }

    @Test
    public void averageIsZeroWithoutScores() {
        Assignment assignment = new Assignment("Exam01", 30);
        assertEquals(0, assignment.calcAssignmentAvg());
    }


    @Test
    public void convertsToAString() {
        Assignment assignment = new Assignment("Exam01", 30);
        String text = assignment.toString();
        assertTrue(text.contains("Exam01"));
        assertTrue(text.contains(assignment.getAssignmentId()));
        assertTrue(text.contains("30.0"));
    }
}
