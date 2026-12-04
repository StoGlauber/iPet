package com.ipet.ipet.controller;

import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.dao.UsuariosDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class LoginController {
    @FXML
    private TextField campoEmail;
    @FXML
    private PasswordField campoSenha;

    ArrayList<Usuario> listaUsuario = UsuariosDAO.carregarUsuario();

    public LoginController() throws IOException {
    }

    @FXML
    public void entrar(ActionEvent actionEvent) throws IOException {
        String email = campoEmail.getText();
        String senha = campoSenha.getText();
        Usuario usuario = UsuariosDAO.buscarPorEmail(email);
        if (usuario !=null && usuario.getSenha_hash().equals(senha)) {
            System.out.println("Login realizado com sucesso");
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ipet/ipet/home.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) campoEmail.getScene().getWindow();
            stage.setScene(new Scene(root));
        } else {
            System.out.println("Email ou senha incorretos");
        }
    }
}