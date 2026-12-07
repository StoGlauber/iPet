package com.ipet.ipet.controller;

import com.ipet.ipet.dao.UsuariosDAO;
import com.ipet.ipet.model.Usuario;
import com.ipet.ipet.model.UsuarioAdotante;
import com.ipet.ipet.model.UsuarioDoador;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.stage.FileChooser;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class CadastroController {
    private File arquivoFoto;

    @FXML
    private TextField txtNome;
    @FXML
    private TextField txtCidade;
    @FXML
    private TextField txtEstado;
    @FXML
    private TextField txtEmail;
    @FXML
    private PasswordField txtSenha;
    @FXML
    private PasswordField txtConfirmarSenha;
    @FXML
    private ChoiceBox<String> cbTipo;
    @FXML
    private ImageView imgFoto;
    @FXML
    private Button btnVoltar;


    private void alerta(Alert.AlertType tipo, String msg) {
        Alert a = new Alert(tipo);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }


    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("ADOTANTE", "DOADOR");
    }

    @FXML
    private void selecionarFoto() {
        FileChooser seletor = new FileChooser();
        seletor.setTitle("Selecionar foto de perfil");
        seletor.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg"));

        File escolhido = seletor.showOpenDialog(txtNome.getScene().getWindow());
        if (escolhido != null) {
            arquivoFoto = escolhido;
            imgFoto.setImage(new Image(escolhido.toURI().toString(), 216, 266, true, true));
        }
    }

    @FXML
    private void voltarLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ipet/ipet/view/tela_de_login.fxml"));
            Parent raiz = loader.load();
            btnVoltar.getScene().setRoot(raiz);
        } catch (IOException e) {
            alerta(Alert.AlertType.ERROR, "Não foi possível voltar ao login.");
        }
    }

    @FXML
    private void cadastrar() {
        String nome = UsuariosDAO.limpar(txtNome.getText().trim());
        String email = UsuariosDAO.limpar(txtEmail.getText().trim());
        String cidade = UsuariosDAO.limpar("Vitória da Conquista");
        String estado = UsuariosDAO.limpar("Bahia");
        String senha = UsuariosDAO.limpar(txtSenha.getText());
        String tipo = UsuariosDAO.limpar(cbTipo.getValue());

        if (nome.isEmpty() || email.isEmpty() || cidade.isEmpty() || estado.isEmpty()) {
            alerta(Alert.AlertType.WARNING, "Preencha todos os campos.");
            return;
        }
        if (senha.length() < 6) {
            alerta(Alert.AlertType.WARNING, "A senha precisa de 6 caracteres ou mais.");
            return;
        }
        if (!senha.equals(txtConfirmarSenha.getText())) {
            alerta(Alert.AlertType.WARNING, "As senhas não conferem.");
            return;
        }
        if (tipo == null) {
            alerta(Alert.AlertType.WARNING, "Escolha o tipo de usuário.");
            return;
        }

        try {
            if (UsuariosDAO.buscarPorEmailOptimal(email).isPresent()) {
                alerta(Alert.AlertType.WARNING, "Este e-mail já está cadastrado.");
                return;
            }

            String foto = arquivoFoto != null ? copiarFoto(arquivoFoto) : "fotos/usuario/dyn-633c410bf35a53d7c59ca706d38a6e58.png";

            Usuario u = tipo.equals("DOADOR")
                    ? new UsuarioDoador(nome, 0, cidade, estado, email, senha, foto)
                    : new UsuarioAdotante(nome, 0, cidade, estado, email, senha, foto);

            UsuariosDAO.inserir(u);
            alerta(Alert.AlertType.INFORMATION, "Cadastro realizado!");
            voltarLogin();
        } catch (IOException e) {
            alerta(Alert.AlertType.ERROR, "Erro ao salvar: " + e.getMessage());
        }
    }



    @FXML
    public void selecionarFoto(ActionEvent actionEvent) {

        FileChooser seletor = new FileChooser();

        seletor.setTitle("Selecionar foto de perfil");

        seletor.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg"));
        arquivoFoto = seletor.showOpenDialog(txtNome.getScene().getWindow());
        if(arquivoFoto.toURI().toString() != null && !arquivoFoto.toURI().toString().isBlank()) {
            Image image = new Image(arquivoFoto.toURI().toString());
            imgFoto.setImage(image);
        }
    }


    private String copiarFoto(File origem) throws IOException {
        File pasta = new File("fotos", "usuario");
        pasta.mkdirs();
        String nome = origem.getName();
        String ext = nome.contains(".") ? nome.substring(nome.lastIndexOf('.')).toLowerCase() : "";
        String novoNome = UUID.randomUUID() + ext;
        Files.copy(origem.toPath(), new File(pasta, novoNome).toPath(),
                StandardCopyOption.REPLACE_EXISTING);
        return "fotos/usuario/" + novoNome;
   }
}