public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = "Unknown";
        this.id = "Unknown";
        this.major = "Unknown";

        setName(name);
        setId(id);
        setMajor(major);

        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Error: Name cannot be empty.");
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id;
        } else {
            System.out.println("Error: ID cannot be empty.");
        }
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major != null && !major.trim().isEmpty()) {
            this.major = major;
        } else {
            System.out.println("Error: Major cannot be empty.");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Error: GPA must be between 0 and 4.");
        }
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        } else {
            System.out.println("Error: Credits cannot be negative.");
        }
    }

    public void addCredits(int c) {
        if (c >= 0) {
            credits = credits + c;
        } else {
            System.out.println("Error: Added credits cannot be negative.");
        }
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    public String toString() {
        return "Student: " + name
                + ", ID: " + id
                + ", Major: " + major
                + ", GPA: " + gpa
                + ", Credits: " + credits;
    }
}