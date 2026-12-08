package com.ipet.ipet.controller;

import com.ipet.ipet.dao.InteressesDAO;
import com.ipet.ipet.model.Interesse;
import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.util.CartaoSolicitado;
import com.ipet.ipet.util.Sessao;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

public class SolicitacoesAdotanteController {
    @FXML
    private VBox listaSolicitados;
    @FXML
    private Label mensagemSemSolicitados;

    @FXML
    public void initialize() {
        listarCartoes();
    }

    public void listarCartoes() {
        listaSolicitados.getChildren().clear();
        ArrayList<Interesse> lista = new ArrayList<>();
        Usuario logado = Sessao.getUsuarioLogado();
        try {
            if (logado != null) {
                lista = InteressesDAO.listarPorAdotante(logado.getId());
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar solicitações: " + e.getMessage());
        }

        mensagemSemSolicitados.setVisible(lista.isEmpty());
        mensagemSemSolicitados.setManaged(lista.isEmpty());

        for (Interesse interesse : lista) {
            listaSolicitados.getChildren().add(new CartaoSolicitado(interesse, e -> cancelar(interesse)));
        }
    }

    private void cancelar(Interesse interesse) {
        try {
            interesse.cancelar();
            InteressesDAO.atualizar(interesse);
            listarCartoes();
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível cancelar a solicitação.");
            alerta.showAndWait();
        }
    }
}