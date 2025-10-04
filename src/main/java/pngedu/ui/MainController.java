package pngedu.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Dialog;
import javafx.scene.control.TabPane;
import javafx.scene.control.Alert;



public class MainController {
    @FXML private TabPane tabPane;


    @FXML
    private void onAbout() {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("About");
        a.setHeaderText("PNG Education Manager");
        a.setContentText(
                "This application supports academic record management\n" +
                "for primary schools, high schools, and universities in PNG.\n\n" +
                "Features include:\n" +
                "- Student Registration and Profile Management\n" +
                "- Course Enrollment\n" +
                "- Test/Assignment Scores Entry\n" +
                "- Report Card Generation\n\n" +
                "Developed using JavaFX and OOP concepts.");
        a.showAndWait();
    }
}
