package pngedu.model;

public class Grade {

    private Course course;
    private int score; // 0–100

    public Grade(Course course, int score) {
        this.course = course;
        setScore(score); // use setter to enforce encapsulation
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        if (course != null) {
            this.course = course;
        }
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        // Encapsulation: enforce 0–100 range
        if (score >= 0 && score <= 100) {
            this.score = score;
        } else {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
    }

    @Override
    public String toString() {
        return course.getCode() + " - " + course.getTitle() + ": " + score;
    }
}