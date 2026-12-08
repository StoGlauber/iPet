package com.ipet.ipet.util;

import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.StatusSolicitacao;
import com.ipet.ipet.model.Usuario;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import com.ipet.ipet.model.Interesse;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.io.File;

import java.io.IOException;
import java.util.Optional;

public class CartaoSolicitacao extends HBox {

    public CartaoSolicitacao(Interesse interesse, EventHandler<ActionEvent> aoAceitar, EventHandler<ActionEvent> aoRecusar) {
        super(14);
        setAlignment(Pos.CENTER_LEFT);
        setPadding(new Insets(12));
        setStyle("-fx-background-color: #e1e1e1; -fx-background-radius: 12;");

        Usuario adotante = buscarAdotante(interesse.getIdAdotante());
        String nomeAnimal = buscarNomeAnimal(interesse.getIdAnimal());

        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);

        getChildren().addAll(criarFoto(adotante), criarTextos(interesse, adotante, nomeAnimal), espaco, criarStatus(interesse));

        if (interesse.getStatus() == StatusSolicitacao.PENDENTE) {
            getChildren().addAll(criarBotao("Aceitar", "#407480", aoAceitar), criarBotao("Recusar", "#2C3E42", aoRecusar));
        }

    }

    private Usuario buscarAdotante(int idAdotante) {
        try {
            Optional<Usuario> adotante = new UsuariosDAO().buscarPorId(idAdotante);
            if (adotante.isPresent()) {
                return adotante.get();
            }
        } catch (IOException e) {
            System.out.println("Erro ao buscar adotante: " + e.getMessage());
        }
        return null;
    }

    private String buscarNomeAnimal(int idAnimal) {
        try {
            Optional<Animal> animal = new AnimaisDAO().buscarPorId(idAnimal);
            if (animal.isPresent()) {
                return animal.get().getNome();
            }
        } catch (IOException e) {
            System.out.println("Erro ao buscar animal: " + e.getMessage());
        }
        return "Animal não encontrado";
    }

    private ImageView criarFoto(Usuario adotante){
        ImageView fotoView = new ImageView();
        fotoView.setFitHeight(72);
        fotoView.setFitWidth(72);
        fotoView.setPreserveRatio(true);
        if (adotante != null && adotante.getFoto() != null && !adotante.getFoto().isBlank()) {
            File arquivo = new File(adotante.getFoto());
            if (arquivo.exists()) {
                fotoView.setImage(new Image(arquivo.toURI().toString()));
            }
        }
        return fotoView;
    }

    private Label criarStatus(Interesse interesse) {
        Label status = new Label(interesse.getStatus().toString());
        status.setPrefWidth(110);
        status.setAlignment(Pos.CENTER);
        status.setStyle("-fx-background-color: #ad6b39; -fx-background-radius: 20; -fx-padding: 6 0 6 0; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px;");
        return status;
    }

    private VBox criarTextos(Interesse interesse, Usuario adotante, String nomeAnimal) {
        Label nome = new Label("Adotante não encontrado");
        Label detalhe = new Label("");
        if (adotante != null) {
            nome.setText(adotante.getNome());
            detalhe.setText(adotante.getCidade() + " • " + adotante.getEmail());
        }
        Label querAdotar = new Label("Quer adotar: " + nomeAnimal);

        nome.setStyle("-fx-text-fill: #1e1e1e; -fx-font-size: 18; -fx-font-weight: bold;");
        querAdotar.setStyle("-fx-text-fill: #7f8080; -fx-font-size: 14;");
        detalhe.setStyle("-fx-text-fill: #7f8080; -fx-font-size: 13;");

        VBox textos = new VBox(4);
        textos.getChildren().addAll(nome, querAdotar, detalhe);

        if (!interesse.getMensagem().isBlank()) {
            Label mensagem = new Label("\"" + interesse.getMensagem() + "\"");
            mensagem.setWrapText(true);
            mensagem.setStyle("-fx-text-fill: #1e1e1e; -fx-font-size: 13;");
            textos.getChildren().add(mensagem);
        }
        return textos;
    }

    private Button criarBotao(String texto, String cor, EventHandler<ActionEvent> acao) {
        Button botao = new Button(texto);
        botao.setStyle("-fx-background-color: " + cor + "; -fx-background-radius: 8; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-cursor: hand;");
        botao.setOnAction(acao);
        return botao;
    }


}