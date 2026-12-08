module com.ipet.ipet {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.ipet.ipet to javafx.fxml;
    opens com.ipet.ipet.controller to javafx.fxml;
    exports com.ipet.ipet;
    opens com.ipet.ipet.util to javafx.fxml;
}