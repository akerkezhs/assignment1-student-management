# Assignment 1: Object-Oriented Student Management System

**Author:** Zhaksylyk Akerke, group BDA-2601
**Course:** Object-Oriented Programming, Astana IT University

## A. Project Overview

This project is a console Java application that models a simple student management system. It contains two core classes, `Student` and `Course`, and a `Main` driver program that demonstrates their work.

**Goals:**
- Model students with private data and controlled access.
- Group students into a course using an array of objects.
- Calculate statistics: average GPA, highest-credit student, top student by GPA, number of honors students and total credits.

**Integration of learned topics:**
- **Java fundamentals:** data types, variables, conditions, loops and arrays are used in all classes.
- **Classes and objects:** constructors, methods and data fields in `Student` and `Course`.
- **Encapsulation and data hiding:** all fields are `private`, access only through getters and setters.
- **Validation:** setters and methods throw `IllegalArgumentException` or print errors for invalid input (negative credits, GPA outside 0.0-4.0, wrong array index).
- **Composition:** `Course` contains an array of `Student` objects (a course *has* students).
- **Arrays of objects and static methods:** `getTopStudent`, `countHonors`, `totalCredits` in `Main`.

## B. Class Descriptions

### Student
| Field | Type | Description |
|-------|------|-------------|
| name | String | Full name |
| id | String | Student ID |
| major | String | Academic program |
| gpa | double | Current GPA (0.0 - 4.0) |
| credits | int | Total earned credits |

**Constructor:** `Student(String name, String id, String major)` sets name, id, major, and initializes `gpa = 0.0`, `credits = 0`.

**Methods:**
- Getters and setters for all fields (setters validate input).
- `addCredits(int c)` increases credits by a positive value.
- `updateGPA(double newGPA)` sets the GPA after validation.
- `isHonors()` returns `true` if GPA >= 3.5.
- `toString()` returns a readable description of the student.

### Course
**Fields:** `courseName`, `instructor`, `students[]` (array of `Student`).

**Constructor:** `Course(String courseName, String instructor, int size)` creates an empty array of the given size.

**Methods:**
- `addStudent(Student s, int index)` inserts a student, with checks for invalid index and null.
- `courseAverageGPA()` average GPA of enrolled students (0.0 if empty).
- `highestCreditStudent()` student with the most credits.
- `toString()` course summary.

**Composition:** `Course` owns an array of `Student` objects. This is a "has-a" relationship: a course is made up of students, and it works with them only through their public methods (`getGpa()`, `getCredits()`).

### Main
Contains the driver code and three static methods:
- `Student getTopStudent(Student[] arr)`
- `int countHonors(Student[] arr)`
- `int totalCredits(Student[] arr)`

## C. Instructions to Compile and Run

```bash
git clone https://github.com/akerkezhs/assignment1-student-management.git
cd assignment1-student-management/src
javac *.java
java Main
```

## D. Screenshots

### Program output
![Program output](docs/screenshots/output.png)

## E. Reflection

In this assignment I learned how to design classes in Java with proper encapsulation, how to write constructors, getters and setters with validation, and how to connect classes through composition. I also practiced working with arrays of objects, writing static helper methods, and keeping a clean Git workflow with meaningful commits.

The main challenges were handling edge cases (null elements in the array, invalid indexes, an empty course) and deciding where validation should live. Encapsulation helped a lot: because fields are private and changed only through methods, the object can never end up in an invalid state, for example with a negative number of credits or a GPA above 4.0. OOP also made the code easier to read, reuse and test, since each class has one clear responsibility.
