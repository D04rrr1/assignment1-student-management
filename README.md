# Student Management System

Assignment 1 — Object-Oriented Programming  
Student: Dariya

## 1. Project Overview

This project is a Java console application for managing students and a
course. It stores student information, updates GPAs and earned credits,
and calculates statistics using an array of five students.

The project applies Java fundamentals and object-oriented programming:
- Classes, objects, and constructors
- Private fields and encapsulation
- Getters and setters with validation
- Arrays of objects
- Loops and conditional statements
- Static methods
- Method overriding with toString()

## 2. Student Class

The Student class represents an individual student.

### Fields

All fields are private:

| Field | Type | Purpose |
|---|---|---|
| name | String | Student's name |
| id | String | Student's ID |
| major | String | Academic program |
| gpa | double | Current GPA |
| credits | int | Total earned credits |

### Constructor

The constructor accepts the student's name, ID, and major.
It initializes GPA to 0.0 and credits to 0.

### Methods

- Getters return the values of all five fields.
- Setters update the fields and validate input.
- addCredits(int c) increases the student's earned credits.
- updateGPA(double newGPA) updates GPA through the GPA setter.
- isHonors() returns true when GPA is at least 3.5.
- toString() returns a readable description of the student.

### Validation

Names, IDs, and majors cannot be null or blank.
GPA must be a finite number between 0.0 and 4.0.
Credits and added credits cannot be negative.

The project assumes a GPA scale of 0.0–4.0.

## 3. Course Class

The Course class stores:
- courseName — the course name
- instructor — the instructor's name
- students — an array of Student objects

Its constructor accepts the course name, instructor, and array size.
The course name and instructor cannot be blank, and the size must be positive.

### Methods

- addStudent(Student s, int index) inserts a student at the specified index.
- courseAverageGPA() calculates the average GPA of enrolled students.
- highestCreditStudent() returns the student with the most earned credits.
- toString() returns the course name, instructor, enrollment, and capacity.

The Course class demonstrates the composition relationship required by
the assignment: a course contains an array of Student objects.
It accesses student data through public methods rather than directly
accessing private fields.

Empty positions in the array are skipped during calculations.
An empty course has an average GPA of 0.0, and its highest-credit student
is null. If students have equal maximum credits, the first one found is returned.

The addStudent method rejects null students and indexes outside the array.

## 4. Main Program and Array Processing

Main.java is the entry point of the application.

The program:
1. Creates an array of five Student objects.
2. Updates their GPAs and earned credits.
3. Prints each student's details using toString().
4. Creates a course and inserts the students.
5. Prints the course summary, average GPA, and highest-credit student.
6. Prints the results of three separate static methods.

### Required Static Methods

| Method | Purpose |
|---|---|
| getTopStudent(Student[] arr) | Finds the student with the highest GPA |
| countHonors(Student[] arr) | Counts students with GPA of at least 3.5 |
| totalCredits(Student[] arr) | Adds the students' earned credits |

These methods use loops and conditional logic.
They skip null positions and reject a null array.
For an empty array, getTopStudent returns null, while countHonors
and totalCredits return 0. GPA ties keep the first student found.

## 5. Project Structure

```text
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

## 6. Compile and Run

### Requirements

A Java Development Kit (JDK) version 11 or newer is required.

### Using a Terminal

Open a terminal in the project root and run:

```bash
cd src
javac *.java
java Main
```

### Using IntelliJ IDEA

1. Open the project.
2. Make sure a JDK is configured.
3. Open src/Main.java.
4. Run the main method.

## 7. Sample Data and Expected Results

| Student | GPA | Credits | Honors |
|---|---:|---:|---|
| Dariya | 3.8 | 30 | Yes |
| Aruzhan | 3.5 | 45 | Yes |
| Ali | 2.9 | 60 | No |
| Dana | 4.0 | 25 | Yes |
| Dias | 3.2 | 40 | No |

Expected calculations:
- Average GPA: approximately 3.48
- Highest GPA student: Dana, with GPA 4.0
- Highest-credit student: Ali, with 60 credits
- Number of honors students: 3
- Total earned credits: 200

The average GPA is calculated as:

```text
(3.8 + 3.5 + 2.9 + 4.0 + 3.2) / 5 = 3.48
```

The total credits are calculated as:

```text
30 + 45 + 60 + 25 + 40 = 200
```

## 8. Program Output Screenshot

The screenshot demonstrates student details, course information,
and the calculated statistics.

![Program output](docs/screenshots/output.png)

## 9. Reflection

Through this assignment, I practiced creating Java classes, initializing
objects with constructors, and processing arrays of objects. I learned
how getters and setters allow other classes to work with private data.
Separating the project into Student, Course, and Main helped me understand
the responsibility of each class.

One challenge was understanding where constructors and methods belong
inside a class. I also worked on displaying calculated values and using
Git to upload the project to GitHub. Encapsulation helps keep student
information valid because setters can reject incorrect values.
Dividing the program into classes and methods makes the code easier
to read, reuse, and maintain.# Student Management System

Assignment 1 — Object-Oriented Programming  
Student: Dariya

## 1. Project Overview

This project is a Java console application for managing students and a
course. It stores student information, updates GPAs and earned credits,
and calculates statistics using an array of five students.

The project applies Java fundamentals and object-oriented programming:
- Classes, objects, and constructors
- Private fields and encapsulation
- Getters and setters with validation
- Arrays of objects
- Loops and conditional statements
- Static methods
- Method overriding with toString()

## 2. Student Class

The Student class represents an individual student.

### Fields

All fields are private:

| Field | Type | Purpose |
|---|---|---|
| name | String | Student's name |
| id | String | Student's ID |
| major | String | Academic program |
| gpa | double | Current GPA |
| credits | int | Total earned credits |

### Constructor

The constructor accepts the student's name, ID, and major.
It initializes GPA to 0.0 and credits to 0.

### Methods

- Getters return the values of all five fields.
- Setters update the fields and validate input.
- addCredits(int c) increases the student's earned credits.
- updateGPA(double newGPA) updates GPA through the GPA setter.
- isHonors() returns true when GPA is at least 3.5.
- toString() returns a readable description of the student.

### Validation

Names, IDs, and majors cannot be null or blank.
GPA must be a finite number between 0.0 and 4.0.
Credits and added credits cannot be negative.

The project assumes a GPA scale of 0.0–4.0.

## 3. Course Class

The Course class stores:
- courseName — the course name
- instructor — the instructor's name
- students — an array of Student objects

Its constructor accepts the course name, instructor, and array size.
The course name and instructor cannot be blank, and the size must be positive.

### Methods

- addStudent(Student s, int index) inserts a student at the specified index.
- courseAverageGPA() calculates the average GPA of enrolled students.
- highestCreditStudent() returns the student with the most earned credits.
- toString() returns the course name, instructor, enrollment, and capacity.

The Course class demonstrates the composition relationship required by
the assignment: a course contains an array of Student objects.
It accesses student data through public methods rather than directly
accessing private fields.

Empty positions in the array are skipped during calculations.
An empty course has an average GPA of 0.0, and its highest-credit student
is null. If students have equal maximum credits, the first one found is returned.

The addStudent method rejects null students and indexes outside the array.

## 4. Main Program and Array Processing

Main.java is the entry point of the application.

The program:
1. Creates an array of five Student objects.
2. Updates their GPAs and earned credits.
3. Prints each student's details using toString().
4. Creates a course and inserts the students.
5. Prints the course summary, average GPA, and highest-credit student.
6. Prints the results of three separate static methods.

### Required Static Methods

| Method | Purpose |
|---|---|
| getTopStudent(Student[] arr) | Finds the student with the highest GPA |
| countHonors(Student[] arr) | Counts students with GPA of at least 3.5 |
| totalCredits(Student[] arr) | Adds the students' earned credits |

These methods use loops and conditional logic.
They skip null positions and reject a null array.
For an empty array, getTopStudent returns null, while countHonors
and totalCredits return 0. GPA ties keep the first student found.

## 5. Project Structure

```text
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

## 6. Compile and Run

### Requirements

A Java Development Kit (JDK) version 11 or newer is required.

### Using a Terminal

Open a terminal in the project root and run:

```bash
cd src
javac *.java
java Main
```

### Using IntelliJ IDEA

1. Open the project.
2. Make sure a JDK is configured.
3. Open src/Main.java.
4. Run the main method.

## 7. Sample Data and Expected Results

| Student | GPA | Credits | Honors |
|---|---:|---:|---|
| Dariya | 3.8 | 30 | Yes |
| Aruzhan | 3.5 | 45 | Yes |
| Ali | 2.9 | 60 | No |
| Dana | 4.0 | 25 | Yes |
| Dias | 3.2 | 40 | No |

Expected calculations:
- Average GPA: approximately 3.48
- Highest GPA student: Dana, with GPA 4.0
- Highest-credit student: Ali, with 60 credits
- Number of honors students: 3
- Total earned credits: 200

The average GPA is calculated as:

```text
(3.8 + 3.5 + 2.9 + 4.0 + 3.2) / 5 = 3.48
```

The total credits are calculated as:

```text
30 + 45 + 60 + 25 + 40 = 200
```

## 8. Program Output Screenshot

The screenshot demonstrates student details, course information,
and the calculated statistics.

![Program output](docs/screenshots/output.png)

## 9. Reflection

Through this assignment, I practiced creating Java classes, initializing
objects with constructors, and processing arrays of objects. I learned
how getters and setters allow other classes to work with private data.
Separating the project into Student, Course, and Main helped me understand
the responsibility of each class.

One challenge was understanding where constructors and methods belong
inside a class. I also worked on displaying calculated values and using
Git to upload the project to GitHub. Encapsulation helps keep student
information valid because setters can reject incorrect values.
Dividing the program into classes and methods makes the code easier
to read, reuse, and maintain.