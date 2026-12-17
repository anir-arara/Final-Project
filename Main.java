package org.example;

public class Main {
    public static void main() {
        Department department = new Department("computer science");
        Address address = new Address(821, "sherbrooke street", "montreal", Province.QC, "h4l3x9");

        Student ethan = new Student("ethan collins", Gender.MALE, address, department);
        Student lucas = new Student("lucas bennett", Gender.MALE, address, department);
        Student ava = new Student("ava harrington", Gender.FEMALE, address, department);

        Course course = new Course("programming 1", 3, department);
        course.addAssignment("Assignment01", 10);
        course.addAssignment("Assignment02", 10);
        course.addAssignment("Assignment03", 10);
        course.addAssignment("Exam01", 30);
        course.addAssignment("Exam02", 40);

        ethan.registerCourse(course);
        lucas.registerCourse(course);
        ava.registerCourse(course);

        course.generateScores();
        course.displayScores();

        System.out.println();
        System.out.println(course);
        System.out.println(ethan);

        System.out.println("Ethan drops the course: " + ethan.dropCourse(course));
        System.out.println("Ethan drops the course again: " + ethan.dropCourse(course));
        System.out.println();
        course.displayScores();
    }
}
