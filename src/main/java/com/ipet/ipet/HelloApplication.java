
package com.ipet.ipet;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource(
                        "/com/ipet/ipet/view/tela_de_login.fxml"
                )
        );

        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("iPet");
        stage.setScene(scene);
        stage.show();
    }
}
