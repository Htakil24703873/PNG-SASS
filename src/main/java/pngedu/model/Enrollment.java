package pngedu.model;

public class Enrollment {

    private Student student;
    private Course course;
    private Grade grade; // optional, may be null if not yet entered

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = null; // initially no grade
    }

    public Enrollment(Student student, Course course, int score) {
        this.student = student;
        this.course = course;
        this.grade = new Grade(course, score);
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        if (student != null) this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        if (course != null) this.course = course;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(int score) {
        if (this.grade == null) {
            this.grade = new Grade(course, score);
        } else {
            this.grade.setScore(score);
        }
    }

    @Override
    public String toString() {
        String studentName = student != null ? student.getName() : "Unknown Student";
        String courseTitle = course != null ? course.getTitle() : "Unknown Course";
        String scoreText = grade != null ? String.valueOf(grade.getScore()) : "N/A";
        return studentName + " | " + courseTitle + " | Score: " + scoreText;
    }
}
