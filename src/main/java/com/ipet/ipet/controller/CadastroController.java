package com.ipet.ipet.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;

public class CadastroController {
    private File arquivoFoto;

    @FXML
    private TextField campoNome;


    
    @FXML
    private TextField campoCidade;

    @FXML
    private TextField campoEstado;
    @FXML
    private TextField campoEmail;
    @FXML
    private PasswordField campoSenha;
    @FXML
    private PasswordField campoConsfirmarSenha;

    @FXML
    public void selecionarFoto(ActionEvent actionEvent) {

        FileChooser seletor = new FileChooser();

        seletor.setTitle("Selecionar foto de perfil");

        seletor.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Imagens", "*.png", "*.jpg", "*.jpeg"
                )
        );

        arquivoFoto = seletor.showOpenDialog(
                campoNome.getScene().getWindow()
        );

    }
}