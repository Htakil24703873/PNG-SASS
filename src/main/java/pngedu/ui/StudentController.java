package pngedu.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import pngedu.model.Student;

public class StudentController {

    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField ageField;
    @FXML private TextField genderField;
    @FXML private TextField studentNumberField;
    @FXML private TextField programField;

    @FXML private ListView<Student> studentListView;

    private final ObservableList<Student> students = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Bind the ObservableList to the ListView
        studentListView.setItems(students);
    }

    @FXML
    private void addStudent() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String gender = genderField.getText();
            String studentNumber = studentNumberField.getText();
            String program = programField.getText();

            if (id.isEmpty() || name.isEmpty() || studentNumber.isEmpty() || program.isEmpty()) {
                showAlert("Please fill in all required fields.");
                return;
            }

            Student student = new Student(id, name, age, gender, studentNumber, program);
            students.add(student);
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Invalid age. Please enter a valid number.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error adding student: " + e.getMessage());
        }
    }

    @FXML
    private void clearFields() {
        idField.clear();
        nameField.clear();
        ageField.clear();
        genderField.clear();
        studentNumberField.clear();
        programField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}