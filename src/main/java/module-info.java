module com.example.steam {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.steam to javafx.fxml;
    opens images to javafx.fxml;
    exports com.example.steam;
}