package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Course {

    private static int nextId = 1;

    @EqualsAndHashCode.Include
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * checks if the sum of the weights of all the assignments equals to 100
     * @return true if the sum of the weights is 100, false otherwise
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;
        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }
        return Math.abs(sum - 100) < 0.0001;
    }

    /**
     * adds a student to the course, a null score is added to every assignment and to the final scores
     * @param student the student to register
     * @return false if the student is already registered, true otherwise
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);
        return true;
    }

    /**
     * removes a student from the course, with the scores of that student
     * @param student the student to remove
     * @return false if the student is not registered, true otherwise
     */
    public boolean removeStudent(Student student) {
        int index = registeredStudents.indexOf(student);
        if (index < 0) {
            return false;
        }
        registeredStudents.remove(index);
        for (Assignment assignment : assignments) {
            assignment.getScores().remove(index);
        }
        finalScores.remove(index);
        return true;
    }

    /**
     * calculates the weighted average of every student, a score that is null is counted as 0
     * @return the weighted averages (rounded), in the same order as the registered students
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }
            averages[i] = (int) Math.round(total);
        }
        return averages;
    }

    /**
     * adds a new assignment to the course, with a null score for every registered student
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignment (in percent)
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    /**
     * generates random scores for every assignment and student, then calculates the final score of every student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
        int[] averages = calcStudentsAverage();
        finalScores.clear();
        for (int average : averages) {
            finalScores.add(average);
        }
    }

    /**
     * displays the scores of the course in a table, with the average of every assignment
     */
    public void displayScores() {
        System.out.println("Course: " + courseName + "(" + courseId + ")");

        System.out.print(String.format("%-20s", ""));
        for (Assignment assignment : assignments) {
            System.out.print(String.format("%15s", assignment.getAssignmentName()));
        }
        System.out.println(String.format("%15s", "Final Score"));

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.print(String.format("%-20s", registeredStudents.get(i).getStudentName()));
            for (Assignment assignment : assignments) {
                System.out.print(String.format("%15s", scoreToString(assignment.getScores().get(i))));
            }
            System.out.println(String.format("%15s", scoreToString(finalScores.get(i))));
        }

        System.out.print(String.format("%-20s", "Average"));
        for (Assignment assignment : assignments) {
            System.out.print(String.format("%15d", Math.round(assignment.calcAssignmentAvg())));
        }
        System.out.println();
    }

    private String scoreToString(Integer score) {
        if (score == null) {
            return "-";
        }
        return String.valueOf(score);
    }

    public String toSimplifiedString() {
        return String.format("Course ID: %s, Name: %s, Credits: %.1f, Department: %s",
                courseId, courseName, credits, departmentName());
    }

    @Override
    public String toString() {
        String result = toSimplifiedString() + "\n";
        result += "Assignments:\n";
        for (Assignment assignment : assignments) {
            result += "  " + assignment + "\n";
        }
        result += "Registered students:\n";
        for (Student student : registeredStudents) {
            result += "  " + student.toSimplifiedString() + "\n";
        }
        result += "Assignment weights valid: " + isAssignmentWeightValid();
        return result;
    }

    private String departmentName() {
        if (department == null) {
            return null;
        }
        return department.getDepartmentName();
    }
}
