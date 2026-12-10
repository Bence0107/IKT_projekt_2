module com.example.konyvtar_2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.konyvtar_2 to javafx.fxml;
    exports com.example.konyvtar_2;
}