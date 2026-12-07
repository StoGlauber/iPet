package com.ipet.ipet.controller;

import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.util.Sessao;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;

public class PerfilAdotanteController {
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

    public void initialize(){
        listarDadosUsuarioPerfil();
    }
}
