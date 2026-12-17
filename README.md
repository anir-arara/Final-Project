
# Final Project

Introduction to Programming (420-SF1-RE) - Final Project

**Student name:** Anir Arara
**Student number:** 2618219

## Description

A small student / course management system written in Java with Maven, Lombok and JUnit.

The project has six classes:

- `Address`: street number, street, city, province (`Province` enum) and postal code. A postal code must follow the format `CDCDCD` (letter, digit, letter, digit, letter, digit), e.g. `A1B2C3`. The static method `isPostalCodeValid` checks it before it is assigned in the constructor or the setter.
- `Department`: id generated automatically (`D01`, `D02`, ...) and a name that can only contain letters and spaces.
- `Student`: id generated automatically, name, `Gender`, address, department and the list of registered courses. A student can register for and drop a course.
- `Assignment`: id generated automatically, name, weight and the scores of the students. It can calculate its average and generate random scores.
- `Course`: id generated automatically (`C-D01-01`), name, credits, department, assignments and registered students. It can check that the weights of its assignments add up to 100, calculate the weighted average of every student, generate scores and display them in a table.
- `util.Util`: the static method `toTitleCase`, used for student, department and course names.

`Main` creates a department, students and a course, generates random scores and displays them.

Simple methods (getters, setters, `equals`) are generated with Lombok. Every other method that can be tested has a unit test in `src/test/java`. Methods that use random numbers or only print (`generateRandomScore`, `generateScores`, `displayScores`) are not tested.

## Class diagram

![Class diagram](<img width="3170" height="763" alt="class-diagram" src="https://github.com/user-attachments/assets/10d22d92-9acf-443e-9936-3cf871c20b81" />)

Static fields and methods are underlined.

