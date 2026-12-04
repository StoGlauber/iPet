package com.ipet.ipet.controller;

import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.model.Animal;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class HomeController {
    @FXML
    private HBox ListaAnimais;

    @FXML
    public void initialize(){
        try{
            AnimaisDAO dao = new AnimaisDAO();
            for (Animal animal : dao.listarDisponiveis()){
                ListaAnimais.getChildren().add(criarCard(animal));
            }
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Erro ao carregar os animais: " + e.getMessage());
            alerta.showAndWait();
        }
    }

    private VBox criarCard(Animal animal){
        Label nome = new Label(animal.getNome());
        VBox card = new VBox(nome);
        return card;
    }
}
