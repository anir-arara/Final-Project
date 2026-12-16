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
public class Student {

    private static int nextId = 1;

    @EqualsAndHashCode.Include
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * registers a course: the course is added to the student, and the student is added to the course
     * (with a null score for every assignment of the course)
     * @return false if the course is already registered, true otherwise
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.registerStudent(this);
        return true;
    }

    /**
     * drops a course: the course is removed from the student, and the student is removed from the course
     * @return false if the course is not registered, true otherwise
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);
        course.removeStudent(this);
        return true;
    }

    public String toSimplifiedString() {
        return String.format("Student ID: %s, Name: %s, Department: %s", studentId, studentName, departmentName());
    }

    @Override
    public String toString() {
        String result = String.format("Student ID: %s, Name: %s, Gender: %s\n", studentId, studentName, gender);
        result += "Address: " + address + "\n";
        result += "Department: " + department + "\n";
        result += "Registered courses:\n";
        for (Course course : registeredCourses) {
            String courseDepartment = null;
            if (course.getDepartment() != null) {
                courseDepartment = course.getDepartment().getDepartmentName();
            }
            result += String.format("  %s, %s, %s\n", course.getCourseId(), course.getCourseName(), courseDepartment);
        }
        return result;
    }

    private String departmentName() {
        if (department == null) {
            return null;
        }
        return department.getDepartmentName();
    }
}
