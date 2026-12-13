public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Dariya", "S001", "Big Data Analysis"),
                new Student("Aruzhan", "S002", "Computer Science"),
                new Student("Ali", "S003", "Information Systems"),
                new Student("Dana", "S004", "Software Engineering"),
                new Student("Dias", "S005", "Computer Science")
        };

        students[0].updateGPA(3.8);
        students[0].addCredits(30);

        students[1].updateGPA(3.5);
        students[1].addCredits(45);

        students[2].updateGPA(2.9);
        students[2].addCredits(60);

        students[3].updateGPA(4.0);
        students[3].addCredits(25);

        students[4].updateGPA(3.2);
        students[4].addCredits(40);

        System.out.println("STUDENTS");
        for (Student student : students) {
            System.out.println(student);
        }

        Course course = new Course(
                "Object-Oriented Programming", "Aidynkyzy Aidana", 5);

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\nCOURSE");
        System.out.println(course);
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest-credit student: " + course.highestCreditStudent());

        System.out.println("\nARRAY STATISTICS");
        System.out.println("Highest GPA student: "
                + getTopStudent(students));
        System.out.println("Honors students: "
                + countHonors(students));
        System.out.println("Total credits: "
                + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException(
                    "Student array cannot be null.");
        }

        Student top = null;

        for (Student student : arr) {
            if (student != null) {
                if (top == null || student.getGpa() > top.getGpa()) {
                    top = student;
                }
            }
        }

        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException(
                    "Student array cannot be null.");
        }

        int count = 0;

        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException(
                    "Student array cannot be null.");
        }

        int total = 0;

        for (Student student : arr) {
            if (student != null) {
                total += student.getCredits();
            }
        }

        return total;
    }
}