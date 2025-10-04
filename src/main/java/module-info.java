module png_education_manager {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.dlsc.formsfx; // if you are using FormsFX

    // Export the model package for other modules or testing
    exports pngedu.model;

    // Open UI packages to JavaFX for reflection (FXMLLoader + Application)
    opens pngedu.ui to javafx.fxml, javafx.graphics;

    // Optionally open model to FXML if any model objects are bound in FXML
    opens pngedu.model to javafx.fxml;
}