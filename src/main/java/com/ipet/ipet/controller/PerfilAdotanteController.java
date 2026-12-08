package com.ipet.ipet.controller;

import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.util.ComMenuUsuario;
import com.ipet.ipet.util.Sessao;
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

public class PerfilAdotanteController implements ComMenuUsuario {
    @FXML
    private Label nomeDoUsuarioPerfil;
    @FXML
    private Label emailDoUsuarioPerfil;
    @FXML
    private Label cidadeDoUsuarioPerfil;
    @FXML
    private Label tipoUsuarioPerfil;
    @FXML
    private ImageView imagemUsuarioPerfil;
    @FXML
    private Button BotaoVoltar;

    @FXML
    private Button botaoSair;

    @Override
    public Button getBotaoMenu() {
        return botaoSair;
    }

    @FXML
    public void sair() {
        deslogar();
    }

    public void listarDadosUsuarioPerfil(){
        Usuario usuarioLogado = Sessao.getUsuarioLogado();

        nomeDoUsuarioPerfil.setText(usuarioLogado.getNome());
        emailDoUsuarioPerfil.setText(usuarioLogado.getEmail());
        cidadeDoUsuarioPerfil.setText(usuarioLogado.getCidade() + " - " + usuarioLogado.getEstado());

        tipoUsuarioPerfil.setText(usuarioLogado.getTipo());

        if(usuarioLogado.getFoto()!=null && !usuarioLogado.getFoto().isBlank()) {
            File arquivoFoto = new File(usuarioLogado.getFoto());
            Image fotoPerfil = new Image(arquivoFoto.toURI().toString());
            imagemUsuarioPerfil.setImage(fotoPerfil);
        }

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

    public void initialize(){
        listarDadosUsuarioPerfil();
        BotaoVoltar.setOnAction(e -> voltar());
    }
}
