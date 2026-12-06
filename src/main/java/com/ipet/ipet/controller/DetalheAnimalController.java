package com.ipet.ipet.controller;
import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.util.ComMenuUsuario;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;
import java.io.IOException;
import java.util.Optional;


public class DetalheAnimalController implements ComMenuUsuario {
    @FXML
    private ImageView ImagemAnimal;
    @FXML
    private Label NomeAnimal;
    @FXML
    private Label StatusAnimal;
    @FXML
    private Label EspecieAnimal;
    @FXML
    private Label RacaAnimal;
    @FXML
    private Label IdadeAnimal;
    @FXML
    private Label PorteAnimal;
    @FXML
    private Label SexoAnimal;
    @FXML
    private Label DescricaoAnimal;
    @FXML
    private Label NomeDoador;
    @FXML
    private Label LocalDoador;
    @FXML
    private Button BotaoVoltar;
    @FXML
    private Button BotaoMenu;

    @FXML
    public void initialize() {
        BotaoVoltar.setOnAction(e -> voltar());
    }

    private void voltar() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/tela_inicial.fxml"));
            Parent raiz = loader.load();
            BotaoVoltar.getScene().setRoot(raiz);
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível voltar para a tela inicial.");
            alerta.showAndWait();
        }
    }

    @Override
    public Button getBotaoMenu() {
        return BotaoMenu;
    }

    @FXML
    public void abrirMenu() {
        mostrarMenu();
    }

    @FXML
    public void abrirPerfil() {
    }

    public void setAnimal(Animal animal) {
        NomeAnimal.setText(animal.getNome());
        StatusAnimal.setText(animal.estaDisponivel() ? "Disponível para adoção" : "Já adotado");
        EspecieAnimal.setText("ESPÉCIE: " + animal.getEspecie());
        RacaAnimal.setText("RAÇA: " + animal.getRaca());
        IdadeAnimal.setText("IDADE: " + animal.getIdade() + (animal.getIdade() == 1 ? " ano" : " anos"));
        PorteAnimal.setText("PORTE: " + animal.getPorte());
        SexoAnimal.setText("SEXO: " + animal.getSexo());
        DescricaoAnimal.setText(animal.getDescricao());
        File arquivo = new File(animal.getFoto());
        if (arquivo.exists()) {
            ImagemAnimal.setImage(new Image(arquivo.toURI().toString()));
        }

        try {
            Optional<Usuario> doador = new UsuariosDAO().buscarPorId(animal.getIdDoador());
            if (doador.isPresent()) {
                NomeDoador.setText(doador.get().getNome());
                LocalDoador.setText(doador.get().getCidade() + " - " + doador.get().getEstado());
            } else {
                NomeDoador.setText("Doador não encontrado");
                LocalDoador.setText("");
            }
        } catch (IOException e) {
            NomeDoador.setText("Doador não encontrado");
            LocalDoador.setText("");
        }
    }


}