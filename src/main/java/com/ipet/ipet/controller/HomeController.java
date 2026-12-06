package com.ipet.ipet.controller;
import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.util.Sessao;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;
import java.util.List;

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
    public void pesquisar() {
        carregarLista(CampoPesquisa.getText());
    };

    @FXML
    public void abrirMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/menu_usuario.fxml"));
            VBox painel = loader.load();

            Popup popup = new Popup();
            popup.setAutoHide(true);
            popup.getContent().add(painel);

            Button botaoSair = (Button) painel.lookup("#BotaoSair");
            botaoSair.setOnAction(e -> {
                popup.hide();
                sair();
            });

            Bounds area = BotaoMenu.localToScreen(BotaoMenu.getBoundsInLocal());
            popup.show(BotaoMenu.getScene().getWindow(), area.getMaxX() - 160, area.getMaxY() + 6);
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível abrir o menu.");
            alerta.showAndWait();
        }
    }

    private void sair() {
        try {
            Sessao.encerrar();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/tela_de_login.fxml"));
            Parent raiz = loader.load();
            Stage stage = (Stage) BotaoMenu.getScene().getWindow();
            stage.setScene(new Scene(raiz));
        } catch (IOException e) {
            e.printStackTrace();
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível voltar ao login: " + e.getMessage());
            alerta.showAndWait();
        }
    };

    @FXML
    public void abrirPerfil() {
    }

    private void carregarLista(String busca) {
        ListaAnimaisDisponiveis.getChildren().clear();
        ListaProximos.getChildren().clear();
        try {
            AnimaisDAO dao = new AnimaisDAO();
            List<Usuario> usuarios = UsuariosDAO.carregarUsuario();
            Usuario logado = Sessao.getUsuarioLogado();

            for (Animal animal : dao.listarDisponiveis()) {
                if (!combina(animal, busca)) {
                    continue;
                }

                ListaAnimaisDisponiveis.getChildren().add(criarCard(animal));

                Usuario doador = buscarUsuario(usuarios, animal.getIdDoador());
                if (mesmaCidade(logado, doador)) {
                    ListaProximos.getChildren().add(criarCard(animal));
                }
            }
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Erro ao carregar os animais: " + e.getMessage());
            alerta.showAndWait();
        }
    }

    private boolean combina(Animal animal, String busca) {
        String texto = (animal.getNome() + " " + animal.getRaca() + " "
                + animal.getEspecie() + " " + animal.getDescricao()).toLowerCase();
        return texto.contains(busca.toLowerCase().trim());
    }

    private Usuario buscarUsuario(List<Usuario> usuarios, int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    private boolean mesmaCidade(Usuario a, Usuario b) {
        if (a == null || b == null) {
            return false;
        }
        return a.getCidade().trim().equalsIgnoreCase(b.getCidade().trim());
    }

    @FXML
    public void initialize() {
        carregarLista(" ");
        CampoPesquisa.textProperty().addListener((obs, antigo, novo) -> carregarLista(novo));
    }


    private VBox criarCard(Animal animal) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/card_animal.fxml"));
        VBox card = (VBox) loader.load();
        ImageView imagemView = (ImageView) card.lookup("#ImagemAnimal");

        if (animal.getFoto() != null && !animal.getFoto().isBlank()) {
            File arquivo = new File(animal.getFoto());
            if (arquivo.exists()) {
                Image foto = new Image(arquivo.toURI().toString());
                imagemView.setImage(foto);
            }
        }
        Label nome = (Label) card.lookup("#NomeAnimal");
        nome.setText(animal.getNome());
        Label descricao = (Label) card.lookup("#DescricaoAnimal");
        descricao.setText(animal.getDescricao());
        Label idade = (Label) card.lookup("#IdadeAnimal");
        idade.setText("Idade: " + (animal.getIdade()) + " anos");
        return card;
    }
}
