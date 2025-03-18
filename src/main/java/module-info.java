module com.example.assigment1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.example.assigment1 to javafx.fxml;
    exports com.example.assigment1;
    exports com.example.assigment1.presentation;
    opens com.example.assigment1.presentation to javafx.fxml;
}