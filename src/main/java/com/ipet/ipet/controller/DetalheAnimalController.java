package com.ipet.ipet.controller;

import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.Interesse;
import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.model.UsuarioAdotante;
import com.ipet.ipet.util.ComMenuUsuario;
import com.ipet.ipet.util.Sessao;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import com.ipet.ipet.dao.InteressesDAO;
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
    private Button BotaoInteresse;
    @FXML
    private Animal animalAtual;

    @FXML
    public void initialize() {
        BotaoVoltar.setOnAction(e -> voltar());
        BotaoInteresse.setOnAction(e -> enviarInteresse());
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
        Usuario logado = Sessao.getUsuarioLogado();
        String caminhoFXML;
        if (logado.getTipo().equalsIgnoreCase("DOADOR")) {
            caminhoFXML = "/com/ipet/ipet/view/perfil_doador.fxml";
        } else {
            caminhoFXML = "/com/ipet/ipet/view/perfil_adotante.fxml";
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminhoFXML));
            Parent raiz = loader.load();
            BotaoVoltar.getScene().setRoot(raiz);
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível abrir o perfil.");
            alerta.showAndWait();
        }
    }

    public void setAnimal(Animal animal) {
        animalAtual = animal;
        BotaoInteresse.setDisable(!animal.estaDisponivel());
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

    private void enviarInteresse() {
        Usuario logado = Sessao.getUsuarioLogado();
        if (!(logado instanceof UsuarioAdotante)) {
            mostrarAviso("Apenas adotantes podem solicitar a adoção.");
            return;
        }
        if (!animalAtual.estaDisponivel()) {
            mostrarAviso("Este animal já foi adotado.");
            return;
        }
        try {
            if (InteressesDAO.existePendente(animalAtual.getIdAnimal(), logado.getId())) {
                mostrarAviso("Você já tem uma solicitação pendente para este animal.");
                return;
            }
            TextInputDialog dialogo = new TextInputDialog();
            dialogo.setHeaderText("Mensagem para o doador (opcional)");
            Optional<String> mensagem = dialogo.showAndWait();
            if (!mensagem.isPresent()) {
                return;
            }
            Interesse interesse = new Interesse(animalAtual.getIdAnimal(), logado.getId(), animalAtual.getIdDoador(), mensagem.get());
            InteressesDAO.inserir(interesse);
            mostrarAviso("Solicitação enviada!");
        } catch (IOException e) {
            mostrarAviso("Não foi possível enviar a solicitação.");
        }
    }

    private void mostrarAviso(String texto) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setHeaderText(null);
        alerta.setContentText(texto);
        alerta.showAndWait();
    }


}