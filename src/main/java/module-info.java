module com.ipet.ipet {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ipet.ipet to javafx.fxml;
    exports com.ipet.ipet;
}