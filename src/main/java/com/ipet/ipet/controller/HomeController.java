package com.ipet.ipet.controller;

import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.model.Animal;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class HomeController {
    @FXML
    private FlowPane ListaAnimaisDisponiveis;
    @FXML
    private HBox ListaProximos;
    @FXML
    private ImageView ImagemDestaque;
    @FXML
    private TextField CampoPesquisa;
    @FXML
    private Button BotaoMenu;
    @FXML
    public void pesquisar(){};
    @FXML
    public void abrirMenu(){};
    @FXML
    public void abrirPerfil(){};

    @FXML
    public void initialize() {
        try {
            AnimaisDAO dao = new AnimaisDAO();
            for (Animal animal : dao.listarDisponiveis()) {
                ListaAnimaisDisponiveis.getChildren().add(criarCard(animal));
            }
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Erro ao carregar os animais: " + e.getMessage());
            alerta.showAndWait();
        }
    }

    private VBox criarCard(Animal animal) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/card_animal.fxml"));
        VBox card = (VBox) loader.load();
        Label nome = (Label) card.lookup("#NomeAnimal");
        nome.setText(animal.getNome());
        Label descricao = (Label) card.lookup("#DescricaoAnimal");
        descricao.setText(animal.getDescricao());
        Label idade = (Label) card.lookup("#IdadeAnimal");
        idade.setText("Idade: "+(animal.getIdade())+" anos");
        return card;
    }
}
