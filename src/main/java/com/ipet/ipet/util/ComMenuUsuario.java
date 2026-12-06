package com.ipet.ipet.util;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import javafx.stage.Stage;

import java.io.IOException;

public interface ComMenuUsuario {
    Button getBotaoMenu();

    default void mostrarMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/menu_usuario.fxml"));
            VBox painel = loader.load();

            Popup popup = new Popup();
            popup.setAutoHide(true);
            popup.getContent().add(painel);

            Button botaoSair = (Button) painel.lookup("#BotaoSair");
            botaoSair.setOnAction(e -> {
                popup.hide();
                deslogar();
            });

            Button botaoMenu = getBotaoMenu();
            Bounds area = botaoMenu.localToScreen(botaoMenu.getBoundsInLocal());
            popup.show(botaoMenu.getScene().getWindow(), area.getMaxX() - 160, area.getMaxY() + 6);
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível abrir o menu.");
            alerta.showAndWait();
        }
    }

    default void deslogar() {
        try {
            Sessao.encerrar();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/tela_de_login.fxml"));
            Parent raiz = loader.load();
            Stage stage = (Stage) getBotaoMenu().getScene().getWindow();
            stage.setScene(new Scene(raiz));
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível voltar ao login.");
            alerta.showAndWait();
        }
    }
}