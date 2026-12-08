package com.ipet.ipet.controller;
import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.util.ComMenuUsuario;
import com.ipet.ipet.util.Sessao;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class HomeController implements ComMenuUsuario {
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
    private Button AbrirPerfil;



    @FXML
    public void pesquisar() {
        carregarLista(CampoPesquisa.getText());
    };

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
        Usuario usuariologado = Sessao.getUsuarioLogado();

        String tipo = usuariologado.getTipo();
        String caminhoFXML;

        if(tipo.equalsIgnoreCase("DOADOR")) {
            caminhoFXML = "/com/ipet/ipet/view/perfil_doador.fxml";
        } else if (tipo.equalsIgnoreCase("ADOTANTE")) {
            caminhoFXML = "/com/ipet/ipet/view/perfil_adotante.fxml";

        } else {

            new Alert(
                    Alert.AlertType.ERROR,
                    "Tipo de usuário não reconhecido."
            ).showAndWait();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(caminhoFXML)
            );

            Parent raiz = loader.load();

            AbrirPerfil.getScene().setRoot(raiz);

        } catch (IOException e) {
            new Alert(
                    Alert.AlertType.ERROR,
                    "Não foi possível abrir o perfil: " + e.getMessage()
            ).showAndWait();

            e.printStackTrace();
        }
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

    private void abrirDetalhes(Animal animal, VBox card) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ipet/ipet/view/detalhes_animal.fxml"));
            Parent raiz = loader.load();
            DetalheAnimalController controller = loader.getController();
            controller.setAnimal(animal);
            card.getScene().setRoot(raiz);
        } catch (IOException ex) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível abrir os detalhes do animal.");
            alerta.showAndWait();
        }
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
        card.setOnMouseClicked(e -> abrirDetalhes(animal, card));
        return card;
    }
}
