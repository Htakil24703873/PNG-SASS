package pngedu.ui;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import pngedu.model.Student;
import pngedu.model.Grade;
import pngedu.model.DataStore;

import java.util.List;

public class ReportController {

    @FXML
    private ChoiceBox<Student> studentChoice;

    @FXML
    private TextArea reportArea;

    // Initialize method called automatically by FXMLLoader
    @FXML
    private void initialize() {
        // Load all students into the ChoiceBox
        List<Student> students = DataStore.getAllStudents();
        studentChoice.getItems().addAll(students);

        // Optional: display first student's report by default
        if (!students.isEmpty()) {
            studentChoice.getSelectionModel().selectFirst();
            generateReportForStudent(studentChoice.getValue());
        }
    }

    @FXML
    private void onGenerateReport() {
        Student selected = studentChoice.getValue();
        if (selected != null) {
            generateReportForStudent(selected);
        } else {
            reportArea.setText("No student selected.");
        }
    }

    private void generateReportForStudent(Student student) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== Report Card =====\n\n");
        sb.append("Name: ").append(student.getName()).append("\n");
        sb.append("Student Number: ").append(student.getStudentNumber()).append("\n");
        sb.append("Program: ").append(student.getProgram()).append("\n\n");

        sb.append("Courses & Scores:\n");

        if (student.getGrades().isEmpty()) {
            sb.append("No grades recorded.\n");
        } else {
            for (Grade g : student.getGrades()) {
                sb.append("Course: ").append(g.getCourse().getTitle())
                        .append(" (").append(g.getCourse().getCode()).append(") - ")
                        .append("Score: ").append(g.getScore()).append("\n");
            }
        }

        // Optionally calculate average score
        double avg = student.getGrades().stream()
                .mapToDouble(Grade::getScore)
                .average()
                .orElse(0.0);
        sb.append("\nAverage Score: ").append(String.format("%.2f", avg));

        reportArea.setText(sb.toString());
    }
}
