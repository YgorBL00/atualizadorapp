module com.example.release {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.json;


    opens com.example.release to javafx.fxml;
    exports com.example.release;
}