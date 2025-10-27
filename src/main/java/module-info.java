module com.example.lab_7b {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lab_7b to javafx.fxml;
    exports com.example.lab_7b;
}