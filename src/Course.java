public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException(
                    "Course name cannot be empty.");
        }
        if (instructor == null || instructor.isBlank()) {
            throw new IllegalArgumentException(
                    "Instructor cannot be empty.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException(
                    "Course size must be positive.");
        }

        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException(
                    "Student cannot be null.");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Invalid student index: " + index);
        }

        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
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

        for (Student student : students) {
            if (student != null) {
                if (highest == null
                        || student.getCredits() > highest.getCredits()) {
                    highest = student;
                }
            }
        }

        return highest;
    }

    @Override
    public String toString() {
        int count = 0;

        for (Student student : students) {
            if (student != null) {
                count++;
            }
        }

        return "Course{name='" + courseName
                + "', instructor='" + instructor
                + "', enrolled=" + count
                + ", capacity=" + students.length + "}";
    }
}