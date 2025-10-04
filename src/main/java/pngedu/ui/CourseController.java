package pngedu.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import pngedu.model.Course;
import pngedu.model.DataStore;
import pngedu.model.Student;

public class CourseController {

    @FXML
    private TextField codeField;

    @FXML
    private TextField titleField;

    @FXML
    private TextField creditField;

    @FXML
    private ListView<Course> courseList;

    private ObservableList<Course> courseObservable = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Load existing courses into the ListView
        courseObservable.addAll(DataStore.getAllCourses());
        courseList.setItems(courseObservable);
    }

    @FXML
    private void onAddCourse() {
        try {
            String code = codeField.getText();
            String title = titleField.getText();
            int creditHours = Integer.parseInt(creditField.getText());

            if (code.isEmpty() || title.isEmpty()) {
                return; // optionally show alert
            }

            Course course = new Course(code, title, creditHours);

            // Add to DataStore and observable list
            DataStore.addCourse(course);
            courseObservable.add(course);

            clearFields();
        } catch (NumberFormatException e) {
            // Optionally show alert: invalid credit hours
        }
    }

    @FXML
    private void onOpenEnrollDialog() {
        // Example: Open a simple dialog or link to Score tab for enrollment
        // Implementation depends on your enrollment system
        System.out.println("Enroll student button clicked (implement enrollment logic here)");
    }

    private void clearFields() {
        codeField.clear();
        titleField.clear();
        creditField.clear();
    }
}
