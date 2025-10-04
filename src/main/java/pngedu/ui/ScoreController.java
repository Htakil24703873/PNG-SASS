package pngedu.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import pngedu.model.Student;
import pngedu.model.Course;
import pngedu.model.Grade;
import pngedu.model.DataStore;

public class ScoreController {

    @FXML
    private ChoiceBox<Student> studentChoice;

    @FXML
    private ChoiceBox<Course> courseChoice;

    @FXML
    private TextField scoreField;

    @FXML
    private ListView<String> enrollmentList;

    private ObservableList<String> enrollmentObservable = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Populate ChoiceBoxes
        studentChoice.getItems().addAll(DataStore.getAllStudents());
        courseChoice.getItems().addAll(DataStore.getAllCourses());

        enrollmentList.setItems(enrollmentObservable);

        // Optionally show first student/course selected
        if (!studentChoice.getItems().isEmpty()) {
            studentChoice.getSelectionModel().selectFirst();
        }
        if (!courseChoice.getItems().isEmpty()) {
            courseChoice.getSelectionModel().selectFirst();
        }

        refreshEnrollmentList();
    }

    @FXML
    private void onSaveScore() {
        Student student = studentChoice.getValue();
        Course course = courseChoice.getValue();

        if (student == null || course == null) {
            return; // optionally show alert
        }

        int score;
        try {
            score = Integer.parseInt(scoreField.getText());
            if (score < 0 || score > 100) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            // Optionally show alert for invalid input
            return;
        }

        // Save grade (encapsulation ensures proper update inside Student)
        Grade grade = new Grade(course, score);
        student.addGrade(grade);

        // Clear score field
        scoreField.clear();

        // Refresh enrollment display
        refreshEnrollmentList();
    }

    private void refreshEnrollmentList() {
        enrollmentObservable.clear();
        for (Student s : DataStore.getAllStudents()) {
            for (Grade g : s.getGrades()) {
                enrollmentObservable.add(
                        "Student: " + s.getName() +
                                " | Course: " + g.getCourse().getTitle() +
                                " | Score: " + g.getScore()
                );
            }
        }
    }
}
