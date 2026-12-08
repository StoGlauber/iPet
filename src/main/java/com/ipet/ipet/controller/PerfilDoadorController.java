package com.ipet.ipet.controller;

import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.util.ComMenuUsuario;
import com.ipet.ipet.util.Sessao;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;


public class PerfilDoadorController implements ComMenuUsuario {

    @FXML
    private Button botaoCadastrarAnimal;

    @FXML
    private VBox listaAnimaisPerfil;

    @FXML
    private Label mensagemSemAnimais;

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


    private ArrayList<Animal> listaAnimais = new ArrayList<>();

    @FXML
    public void initialize() throws IOException {
        listarCartoes();
        listarDadosUsuarioPerfil();
    }

    @FXML
    public void cadastrarAnimal(ActionEvent event) {
        try {
            FXMLLoader carregarFXML = new FXMLLoader( //cria objeto da classe fxmlloader que guarda o fxml
                    getClass().getResource("/com/ipet/ipet/view/cadastro_animal.fxml") //getClass retorna a classe atual, getResource busca um recurso dentro do projeto
            );
            Parent raiz = carregarFXML.load(); //Parent é a classe que guarda elemento capaz de conter outros elementos (filhos) no javafx
            //o load() lê o fxml e carrega a hierarquia de todos os elementos graficos. raiz recebe o AnchorPane (subclasse de Parent) nesse caso, elemento que contem todos os outros. o fxml exige q o arquivo siga esse formato (apenas um elemento principal q contem todos os outros por isso o raiz sempre recebe o elemento principal).

            botaoCadastrarAnimal.getScene().setRoot(raiz); //o getscene() retorna a cena de um elemento, nesse caso do Button BotaoCadastrarAnimal
            //uma scene é o conteudo visual de uma janela do javafx.
            //o setRoot atribui o elemento raiz de uma scene. como cada scene so tem um root, ele é substituido pelo Parent raiz.
            //Stage é uma janela, Scene é o conteudo visual de uma janela

        } catch (IOException e) { //exceção de entrada/saida - i/o (ler e gravar arquivos, diretorios etc)
            Alert alerta = new Alert(Alert.AlertType.ERROR); //AlertType é um enum q contem tipos de alerta
            alerta.setHeaderText(null); //setheadertext(string headertext)
            alerta.setContentText("Não foi possível ir para a tela de cadastro de animais.");
            alerta.showAndWait(); //mostra o dialogo e espera o usuario responder
        }

    }

    private HBox criarCartaoAnimal(Animal animal) {
        HBox cartao = new HBox(15); //o parametro é o espaço entre os filhos
        cartao.setAlignment(Pos.CENTER_LEFT); //Pos é um enum com as posições e alinhamentos

        cartao.setPadding(new Insets(15)); //Insets é a classe q define o espaçamento interno de um objeto
        //setPadding recebe o objeto Insets como parametro e aplica ao cartao.

        cartao.setStyle(
                "-fx-background-color: #e1e1e1; -fx-background-radius: 12;"
        );

        ImageView fotoView = new ImageView();
        fotoView.setFitHeight(72);
        fotoView.setFitWidth(72);
        fotoView.setPreserveRatio(true);
        //cria ImageView e estabelece largura e altura e preserva a proporção


        if (animal.getFoto() != null && !animal.getFoto().isBlank()) {
            File arquivo = new File(animal.getFoto());
            if (arquivo.exists()) {
                Image foto = new Image(arquivo.toURI().toString());
                fotoView.setImage(foto);
            }
        }


        Label nome = new Label(animal.getNome());

        Label resumo = new Label(animal.getEspecie().toString() + " • " + animal.getRaca().toUpperCase() + " • " + animal.getIdade() + "ANO(S)");

        nome.setStyle(
                "-fx-text-fill: #1e1e1e; -fx-font-size: 18; -fx-font-weight: bold;"
        );

        resumo.setStyle(
                "-fx-text-fill: #7f8080; -fx-font-size: 14;"
        );
        VBox nomeEResumo = new VBox(7);
        nomeEResumo.setAlignment(Pos.CENTER_LEFT);
        nomeEResumo.getChildren().addAll(nome, resumo);
        Button botaoRemover = new Button("Remover");
        botaoRemover.setVisible(animal.estaDisponivel());
        botaoRemover.setManaged(animal.estaDisponivel());

        Label status = new Label(animal.getStatus().toString());

        botaoRemover.setOnAction(event -> {
            try {
                AnimaisDAO.removerAnimal(animal.getIdAnimal());
                listaAnimaisPerfil.getChildren().clear();
                listarCartoes();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        status.setStyle(
                "-fx-background-color: #407480;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 6 6 6 6;" +
                        "-fx-text-fill: #e1e1e1;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 13px;"
        );

        botaoRemover.setStyle(
                "-fx-background-color: #ad6b39;" +
                        "-fx-background-radius: 8;" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
        );


        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);

        cartao.getChildren().addAll(fotoView, nomeEResumo,espaco, status, botaoRemover);



        return cartao;
    }

    public void listarCartoes() throws IOException {
        Usuario usuarioLogado = Sessao.getUsuarioLogado();
        if (usuarioLogado != null) {
            listaAnimais = AnimaisDAO.listarPorDoador(usuarioLogado.getId());
        } else {
            listaAnimais = new ArrayList<>();
        }

        if (listaAnimais.isEmpty()) {
            mensagemSemAnimais.setVisible(true);
            mensagemSemAnimais.setManaged(true);
        } else {
            mensagemSemAnimais.setVisible(false);
            mensagemSemAnimais.setManaged(false);
        }
        for (Animal animal : listaAnimais) {
            HBox cartaoAnimal = criarCartaoAnimal(animal);

            listaAnimaisPerfil.getChildren().add(cartaoAnimal);
        }
    }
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
}
