# Assignment 1: Object-Oriented Student Management System

**Author:** Lapshin Kirill, ST-2607
**University:** Astana IT University
**Language:** Java

## A. Project Overview

This project is a small student management system written in Java. It models students and a course they are enrolled in, and demonstrates the core ideas of object-oriented programming.

**Classes**

| Class | Purpose |
|---|---|
| `Student` | Stores data about one student (name, ID, major, GPA, credits) and provides methods to update and query it. |
| `Course` | Stores the course name, the instructor and an array of `Student` objects; calculates statistics for the course. |
| `Main` | Driver program: creates students, enrolls them in a course, and processes an array of students with static methods. |

**Program purpose:** keep student records, enroll students in a course, and answer simple questions: who has the most credits, what is the average GPA, who is the top student, how many students are honors students, and how many credits were earned in total.

**Integration of learned topics**

- **Data types, variables, conditions and loops:** used in all calculations (averages, maximum search, counting).
- **Arrays:** `Course` holds a `Student[]`, and `Main` processes an array of five students.
- **Classes, objects, constructors, methods:** `Student` and `Course` have constructors and the required methods.
- **Encapsulation, abstraction, data hiding:** all fields are `private`; the outside code works only through public methods.
- **Getters and setters:** setters validate data, so an object can never get an invalid state.
- **Composition:** a `Course` is composed of `Student` objects.
- **Error handling:** invalid data throws `IllegalArgumentException`; invalid array operations are reported by `Course.addStudent`.

## B. Class Descriptions

### Student

| Field | Type | Description |
|---|---|---|
| `name` | `String` | Full name |
| `id` | `String` | Student ID |
| `major` | `String` | Academic program |
| `gpa` | `double` | Current GPA, from 0.0 to 4.0 |
| `credits` | `int` | Total earned credits |

**Constructor:** `Student(String name, String id, String major)` sets name, ID and major through the validating setters and initializes `gpa = 0.0` and `credits = 0`.

**Methods**

| Method | Description |
|---|---|
| getters / setters | Access to all fields. Setters reject empty text, a GPA outside 0.0-4.0 and negative credits. |
| `addCredits(int c)` | Increases credits by `c`; `c` must be positive. |
| `updateGPA(double newGPA)` | Sets the GPA (validated). |
| `isHonors()` | Returns `true` if GPA >= 3.5. |
| `toString()` | Returns a readable description of the student. |

### Course

| Field | Type | Description |
|---|---|---|
| `courseName` | `String` | Name of the course |
| `instructor` | `String` | Instructor name |
| `students` | `Student[]` | Students enrolled in the course |

**Composition:** `Course` contains an array of `Student` objects, so the relationship is "a course has students". The students are created outside the course and are placed into it by reference, so they exist independently of it.

**Constructor:** `Course(String courseName, String instructor, int size)` validates the arguments and creates an empty array of the given size.

**Methods**

| Method | Description |
|---|---|
| `addStudent(Student s, int index)` | Inserts a student. Rejects `null`, an index outside the array and an occupied position, and prints an error message. |
| `courseAverageGPA()` | Average GPA of enrolled students; empty slots are skipped, and 0.0 is returned for an empty course. |
| `highestCreditStudent()` | Returns the student with the most credits (or `null` if the course is empty). |
| `toString()` | Returns a summary: name, instructor, number of enrolled students, average GPA and the student list. |

### Main (array processing)

| Method | Description |
|---|---|
| `Student getTopStudent(Student[] arr)` | Student with the highest GPA |
| `int countHonors(Student[] arr)` | Number of honors students |
| `int totalCredits(Student[] arr)` | Sum of credits of all students |

## C. Project Structure

```
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       └── output.png
├── README.md
└── .gitignore
```

## D. Instructions to Compile and Run

**Requirements:** JDK 17 or newer.

**Command line**

```bash
cd src
javac *.java
java Main
```

**IntelliJ IDEA:** open the project, make sure the `src` folder is marked as Sources Root, open `Main.java` and click the green Run button next to `main`.

## E. Screenshots

Program output (students, error handling, course, array processing):

![Program output](docs/screenshots/output.png)

**What the output demonstrates**

- **Students:** five `Student` objects are created, their GPA and credits are updated, and they are printed with `toString()`.
- **Error handling:** an invalid GPA (5.0) and negative credits are rejected; adding a student at index 7 and at an occupied position is reported.
- **Course:** all five students are inserted; the highest-credit student is Madina Abenova (50 credits) and the average GPA is 3.48.
- **Array processing:** the top student by GPA is Aruzhan Bekova (3.9), there are 3 honors students, and the total credits are 205.

## F. Reflection

In this assignment I learned how to build a program from several cooperating classes. I practiced making fields private and giving access only through getters, setters and methods, and I saw how composition lets the `Course` class work with `Student` objects. Working with an array of objects helped me understand loops, null checks and searching for a maximum value, and writing static methods for the array tasks showed me how to keep the driver program organized.

The main challenges were handling empty (`null`) positions in the student array and deciding how to validate data without crashing the program. I solved this by checking values in the setters and by checking indexes before inserting a student. Encapsulation made the code safer, because an invalid GPA or negative credits can never be stored in a `Student`. OOP principles also made the code easier to read, test and extend: for example, a new field or method can be added to a class without changing the rest of the program.
