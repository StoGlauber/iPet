package com.ipet.ipet.controller;

import com.ipet.ipet.excecoes.CampoVazioException;
import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.util.Sessao;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField campoEmail;
    @FXML
    private PasswordField campoSenha;
    @FXML
    private Button botaoCadastrar;


    @FXML
    private AnchorPane anchorPane;

    @FXML
    public void initialize() {
        Platform.runLater(() -> {
            Stage stage = (Stage) anchorPane.getScene().getWindow();
            stage.setResizable(false);
        });
    }


    @FXML
    public void entrar(ActionEvent actionEvent) throws IOException {
        String email = campoEmail.getText().trim();
        String senha = campoSenha.getText();

        try {
            if (email.isEmpty() || senha.isEmpty()) {
                throw new CampoVazioException("Algum campo está vazio");
            }
        } catch (CampoVazioException e) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
            return;
        }

        Usuario usuario = UsuariosDAO.buscarPorEmail(email);

        if (usuario != null && usuario.getSenha_hash().equals(senha)) {
            Sessao.setUsuarioLogado(usuario);
            if (Sessao.getUsuarioLogado().getTipo().equals("DOADOR")) {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/ipet/ipet/view/perfil_doador.fxml")
                );
                Parent root = loader.load();
                Stage stage = (Stage) campoEmail.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setResizable(true);
            } else {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/ipet/ipet/view/tela_inicial.fxml")
                );
                Parent root = loader.load();
                Stage stage = (Stage) campoEmail.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setResizable(true);
            }
        } else {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("E-mail ou senha incorretos.");
            alerta.showAndWait();
        }
    } // fim do entrar()

    @FXML
    private void abrirCadastro() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ipet/ipet/view/cadastrar_usuario.fxml")
            );
            Parent raiz = loader.load();
            botaoCadastrar.getScene().setRoot(raiz);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Não foi possível abrir o cadastro.").showAndWait();
        }
    }


}