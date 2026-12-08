package com.ipet.ipet.controller;

import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.dao.InteressesDAO;
import com.ipet.ipet.model.*;
import com.ipet.ipet.util.CartaoSolicitacao;
import com.ipet.ipet.util.Sessao;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

public class SolicitacoesDoadorController {
    @FXML
    private VBox listaSolicitacoes;
    @FXML
    private Label mensagemSemSolicitacoes;

    @FXML
    public void initialize() {
        listarCartoes();
    }


    public void listarCartoes() {
        listaSolicitacoes.getChildren().clear();
        ArrayList<Interesse> lista = new ArrayList<>();
        Usuario logado = Sessao.getUsuarioLogado();
        try {
            if (logado != null) {
                lista = InteressesDAO.listarPorDoador(logado.getId());
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar solicitações: " + e.getMessage());
        }

        mensagemSemSolicitacoes.setVisible(lista.isEmpty());
        mensagemSemSolicitacoes.setManaged(lista.isEmpty());

        for (Interesse interesse : lista) {
            listaSolicitacoes.getChildren().add(new CartaoSolicitacao(interesse, e -> aceitar(interesse), e -> recusar(interesse)));
        }
    }

    private void recusar(Interesse interesse) {
        try {
            interesse.recusar();
            InteressesDAO.atualizar(interesse);
            recarregarPerfil();
        } catch (IOException e) {
            mostrarErro("Não foi possível recusar a solicitação.");
        }
    }

    private void aceitar(Interesse interesse) {
        try {
            interesse.aprovar();
            InteressesDAO.atualizar(interesse);
            InteressesDAO.recusarPendentesDoAnimal(interesse.getIdAnimal());
            Optional<Animal> animal = new AnimaisDAO().buscarPorId(interesse.getIdAnimal());
            if (animal.isPresent()) {
                animal.get().setStatus(StatusAnimal.ADOTADO);
                new AnimaisDAO().atualizar(animal.get());
            }
            recarregarPerfil();
        } catch (IOException e) {
            mostrarErro("Não foi possível aceitar a solicitação.");
        }
    }

    private void mostrarErro(String texto) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setHeaderText(null);
        alerta.setContentText(texto);
        alerta.showAndWait();
    }
    private void recarregarPerfil() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/perfil_doador.fxml"));
            TabPane raiz = loader.load();
            raiz.getSelectionModel().select(2);
            listaSolicitacoes.getScene().setRoot(raiz);
        } catch (IOException e) {
            mostrarErro("Não foi possível atualizar o perfil.");
        }
    }

    private Interesse buscarPendente(Interesse interesse) throws IOException {
        Optional<Interesse> atual = InteressesDAO.buscarPorId(interesse.getId());
        if (atual.isPresent() && atual.get().getStatus() == StatusSolicitacao.PENDENTE) {
            return atual.get();
        }
        return null;
    }
}