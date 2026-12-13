# Student Management System

## Project Overview

This Java console application manages student information and course
enrollment. It demonstrates classes, objects, constructors, encapsulation,
arrays, loops, and conditional logic.

The program creates five students, updates their GPAs and credits, and
calculates course and student statistics.

## Class Descriptions

### Student

Stores a student's name, ID, major, GPA, and earned credits in private fields.

The constructor accepts a name, ID, and major, and initializes GPA and
credits to zero. Getters provide access to the fields, while setters
validate changes.

Additional methods:
- addCredits: increases earned credits.
- updateGPA: updates GPA using validation.
- isHonors: checks whether GPA is at least 3.5.
- toString: returns readable student details.

The implementation assumes a GPA scale from 0.0 to 4.0.

### Course

Stores the course name, instructor, and an array of Student objects.
This represents the composition relationship required by the assignment:
a course contains students.

It supports adding students at an index, calculating average GPA,
finding the student with the most credits, and displaying a course summary.
Empty array positions are skipped in calculations.

### Main

Creates five students and adds them to a course.

Three separate static methods process the student array:
- getTopStudent: finds the highest GPA.
- countHonors: counts honors students.
- totalCredits: calculates total earned credits.

## Compile and Run

Install a JDK. Open a terminal in the project folder and run:

```bash
cd src
javac *.java
java Main