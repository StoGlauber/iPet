package com.ipet.ipet;

import com.ipet.ipet.dao.InteressesDAO;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import com.ipet.ipet.dao.*;

import java.io.File;
import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource(
                        "/com/ipet/ipet/view/tela_de_login.fxml"
                )
        );
        AnimaisDAO.iniciarAnimalCSV();
        UsuariosDAO.iniciarUsuariosCSV();
        InteressesDAO.iniciarInteressesCSV();

        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("iPet");
        if (new File("fotos/icone_janela.png").exists()) {
            File arquivo = new File("fotos/icone_janela.png");
            Image iconApp = new Image(arquivo.toURI().toString());
            stage.getIcons().add(iconApp);
        }

        stage.setScene(scene);
        stage.show();
    }

}
