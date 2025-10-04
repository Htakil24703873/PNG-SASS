package pngedu.model;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {

    private String studentNumber;
    private String program;
    private List<Grade> grades;

    public Student(String id, String name, int age, String gender, String studentNumber, String program) {
        super(id, name, age, gender);
        this.studentNumber = studentNumber;
        this.program = program;
        this.grades = new ArrayList<>();
    }

    // Encapsulation for grades
    public void addGrade(Grade grade) {
        this.grades.add(grade);
    }

    public List<Grade> getGrades() {
        return new ArrayList<>(grades); // return copy for encapsulation
    }

    public void removeGrade(Grade grade) {
        this.grades.remove(grade);
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    @Override
    public String toString() {
        return getName() + " (" + studentNumber + ") - " + program;
    }
}
