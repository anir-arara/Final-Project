package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Assignment {

    private static int nextId = 1;

    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the average score of the assignment, a score that is null (not graded yet) is ignored
     * @return the average score, 0 if there is no score
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    /**
     * generates a random score for every student of the assignment.
     * firstly a random number in [0, 10] is generated, then:
     * 0 -> [0, 60), 1-2 -> [60, 70), 3-4 -> [70, 80), 5-8 -> [80, 90), 9-10 -> [90, 100]
     */
    public void generateRandomScore() {
        for (int i = 0; i < scores.size(); i++) {
            int number = (int) (Math.random() * 11);
            int score;
            if (number == 0) {
                score = (int) (Math.random() * 60);
            } else if (number <= 2) {
                score = 60 + (int) (Math.random() * 10);
            } else if (number <= 4) {
                score = 70 + (int) (Math.random() * 10);
            } else if (number <= 8) {
                score = 80 + (int) (Math.random() * 10);
            } else {
                score = 90 + (int) (Math.random() * 11);
            }
            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return String.format("Assignment ID: %s, Name: %s, Weight: %.1f%%", assignmentId, assignmentName, weight);
    }
}
