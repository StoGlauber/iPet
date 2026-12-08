package com.ipet.ipet.util;

import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.Usuario;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.File;
import com.ipet.ipet.model.Interesse;
import com.ipet.ipet.model.StatusSolicitacao;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import java.time.format.DateTimeFormatter;

import java.io.IOException;
import java.util.Optional;

public class CartaoSolicitado extends VBox {

    public CartaoSolicitado(Interesse interesse, EventHandler<ActionEvent> aoCancelar) {
        super(12);
        setPadding(new Insets(12));
        setStyle("-fx-background-color: #e1e1e1; -fx-background-radius: 16;");

        Animal animal = buscarAnimal(interesse.getIdAnimal());
        Usuario doador = buscarDoador(interesse.getIdDoador());

        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);

        HBox linhaSuperior = new HBox(15);
        linhaSuperior.setAlignment(Pos.CENTER_LEFT);
        linhaSuperior.getChildren().addAll(criarFoto(animal), criarTextos(animal, doador), espaco, criarStatus(interesse));

        getChildren().addAll(linhaSuperior, new Separator(), criarLinhaInferior(interesse, aoCancelar));
        if (interesse.getStatus() == StatusSolicitacao.APROVADA) {
            getChildren().add(criarAviso(interesse, doador));
        }
    }

    private Animal buscarAnimal(int idAnimal) {
        try {
            Optional<Animal> animal = new AnimaisDAO().buscarPorId(idAnimal);
            if (animal.isPresent()) {
                return animal.get();
            }
        } catch (IOException e) {
            System.out.println("Erro ao buscar animal: " + e.getMessage());
        }
        return null;
    }

    private Usuario buscarDoador(int idDoador) {
        try {
            Optional<Usuario> doador = new UsuariosDAO().buscarPorId(idDoador);
            if (doador.isPresent()) {
                return doador.get();
            }
        } catch (IOException e) {
            System.out.println("Erro ao buscar doador: " + e.getMessage());
        }
        return null;
    }

    private ImageView criarFoto(Animal animal) {
        ImageView fotoView = new ImageView();
        fotoView.setFitHeight(115);
        fotoView.setFitWidth(115);
        fotoView.setPreserveRatio(true);
        if (animal != null && animal.getFoto() != null && !animal.getFoto().isBlank()) {
            File arquivo = new File(animal.getFoto());
            if (arquivo.exists()) {
                fotoView.setImage(new Image(arquivo.toURI().toString()));
            }
        }
        return fotoView;
    }

    private VBox criarTextos(Animal animal, Usuario doador) {
        Label nome = new Label("Animal não encontrado");
        Label nomeDoador = new Label("Doador não encontrado");
        Label email = new Label("");
        Label cidade = new Label("");
        if (animal != null) {
            nome.setText(animal.getNome());
        }
        if (doador != null) {
            nomeDoador.setText("Doador: " + doador.getNome());
            email.setText(doador.getEmail());
            cidade.setText("Cidade: " + doador.getCidade());
        }

        nome.setStyle("-fx-text-fill: #1e1e1e; -fx-font-size: 23; -fx-font-weight: bold;");
        nomeDoador.setStyle("-fx-text-fill: #7f8080; -fx-font-size: 16;");
        email.setStyle("-fx-text-fill: #7f8080; -fx-font-size: 16;");
        cidade.setStyle("-fx-text-fill: #7f8080; -fx-font-size: 16;");

        VBox textos = new VBox(6);
        textos.setAlignment(Pos.CENTER_LEFT);
        textos.getChildren().addAll(nome, nomeDoador, email, cidade);
        return textos;
    }

    private Label criarStatus(Interesse interesse) {
        Label status = new Label(interesse.getStatus().toString());
        String fundo = "#cfcfcf";
        String texto = "#7f8080";
        if (interesse.getStatus() == StatusSolicitacao.PENDENTE) {
            fundo = "#f3cec2";
            texto = "#ed592b";
        } else if (interesse.getStatus() == StatusSolicitacao.APROVADA) {
            fundo = "#c9e7d2";
            texto = "#2e7d4f";
        }
        status.setStyle("-fx-background-color: " + fundo + "; -fx-background-radius: 20; -fx-text-fill: " + texto + "; -fx-font-weight: bold; -fx-font-size: 12px; -fx-padding: 5 12 5 12;");
        return status;
    }

    private HBox criarLinhaInferior(Interesse interesse, EventHandler<ActionEvent> aoCancelar) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Label data = new Label("Solicitado em " + interesse.getDataSolicitacao().format(formato));
        data.setStyle("-fx-text-fill: #7f8080; -fx-font-size: 14;");

        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);

        HBox linha = new HBox(10);
        linha.setAlignment(Pos.CENTER_LEFT);
        linha.getChildren().addAll(data, espaco);

        if (interesse.getStatus() == StatusSolicitacao.PENDENTE) {
            Button botaoCancelar = new Button("Cancelar");
            botaoCancelar.setStyle("-fx-background-color: #2C3E42; -fx-background-radius: 12; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;");
            botaoCancelar.setOnAction(aoCancelar);
            linha.getChildren().add(botaoCancelar);
        }
        return linha;
    }
    private Label criarAviso(Interesse interesse, Usuario doador) {
        Label aviso = new Label();
        String fundo = "#f3cec2";
        String texto = "#ed592b";
        if (interesse.getStatus() == StatusSolicitacao.APROVADA) {
            String email = "e-mail não encontrado";
            if (doador != null) {
                email = doador.getEmail();
            }
            aviso.setText("Sua solicitação foi aprovada! Entre em contato com o doador pelo e-mail: " + email);
            fundo = "#c9e7d2";
            texto = "#2e7d4f";
        } else {
            aviso.setText("Sua solicitação foi recusada.");
        }
        aviso.setWrapText(true);
        aviso.setMaxWidth(Double.MAX_VALUE);
        aviso.setStyle("-fx-background-color: " + fundo + "; -fx-background-radius: 12; -fx-text-fill: " + texto + "; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 12 10 12;");
        return aviso;
    }
}