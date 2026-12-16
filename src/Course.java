public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            this.courseName = courseName;
        } else {
            this.courseName = "Unknown";
            System.out.println("Error: Course name cannot be empty.");
        }

        if (instructor != null && !instructor.trim().isEmpty()) {
            this.instructor = instructor;
        } else {
            this.instructor = "Unknown";
            System.out.println("Error: Instructor cannot be empty.");
        }

        if (size > 0) {
            students = new Student[size];
        } else {
            students = new Student[1];
            System.out.println("Error: Invalid size. Using size 1.");
        }
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: Student cannot be null.");
            return;
        }

        if (index < 0 || index >= students.length) {
            System.out.println("Error: Invalid index.");
            return;
        }

        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum = sum + students[i].getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (highest == null) {
                    highest = students[i];
                } else if (students[i].getCredits()
                        > highest.getCredits()) {
                    highest = students[i];
                }
            }
        }

        return highest;
    }

    public String toString() {
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }

        return "Course: " + courseName
                + ", Instructor: " + instructor
                + ", Enrolled: " + count
                + ", Capacity: " + students.length;
    }
}