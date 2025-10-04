package pngedu.model;

import java.util.ArrayList;
import java.util.List;


public class Course {

    private String code;
    private String title;
    private int creditHours;
    private Lecturer lecturer;  // optional
    private List<Enrollment> enrollments; // students enrolled in this course

    public Course(String code, String title, int creditHours) {
        this.code = code;
        this.title = title;
        this.creditHours = creditHours;
        this.enrollments = new ArrayList<>();
    }

    public Course(String code, String title, int creditHours, Lecturer lecturer) {
        this(code, title, creditHours);
        this.lecturer = lecturer;
    }

    // Getters and setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getCreditHours() { return creditHours; }
    public void setCreditHours(int creditHours) { this.creditHours = creditHours; }

    public Lecturer getLecturer() { return lecturer; }
    public void setLecturer(Lecturer lecturer) { this.lecturer = lecturer; }

    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments); // return copy for encapsulation
    }

    public void enrollStudent(Student student) {
        if (student != null && enrollments.stream().noneMatch(e -> e.getStudent().equals(student))) {
            enrollments.add(new Enrollment(student, this));
        }
    }

    public void assignGrade(Student student, int score) {
        for (Enrollment e : enrollments) {
            if (e.getStudent().equals(student)) {
                e.setGrade(score);
                return;
            }
        }
        // If student not enrolled, enroll and assign grade
        Enrollment e = new Enrollment(student, this, score);
        enrollments.add(e);
    }

    @Override
    public String toString() {
        if (lecturer != null) {
            return code + " - " + title + " (" + lecturer.getName() + ")";
        } else {
            return code + " - " + title;
        }
    }
}