
package com.ipet.ipet.controller;

import com.ipet.ipet.dao.AnimaisDAO;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.Especie;
import com.ipet.ipet.model.StatusAnimal;
import com.ipet.ipet.util.Sessao;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class CadastroAnimalController {

    @FXML
    private ImageView imgFoto;

    @FXML
    private Button btnVoltar;

    @FXML
    private Button botaoEscolherFoto;

    @FXML
    private TextField campoNomeAnimal;

    @FXML
    private TextField campoIdadeAnimal;

    @FXML
    private ComboBox<String> campoEspecie;

    @FXML
    private TextField campoRaca;

    @FXML
    private ComboBox<String> campoPorte;

    @FXML
    private ComboBox<String> campoSexo;

    @FXML
    private TextArea campoDescricao;

    @FXML
    private Button botaoCadastrarAnimal;

    private final AnimaisDAO animaisDAO = new AnimaisDAO();

    private String caminhoFoto;


    @FXML
    private void initialize() {

        campoEspecie.getItems().addAll(
                "CACHORRO",
                "GATO",
                "OUTRO"
        );

        campoPorte.getItems().addAll(
                "Pequeno",
                "Médio",
                "Grande"
        );

        campoSexo.getItems().addAll(
                "Macho",
                "Fêmea"
        );
    }


    @FXML
    private void selecionarFoto() {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Selecionar foto do animal");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Imagens",
                        "*.png",
                        "*.jpg",
                        "*.jpeg"
                )
        );

        File arquivo = fileChooser.showOpenDialog(
                imgFoto.getScene().getWindow()
        );

        if (arquivo != null) {

            try {

                Path pastaDestino = Path.of(
                        "fotos/animais"
                );

                Image image = new Image(arquivo.toURI().toString());
                imgFoto.setImage(image);

                Files.createDirectories(pastaDestino);

                String nomeOriginal = arquivo.getName();

                String extensao = nomeOriginal.substring(
                        nomeOriginal.lastIndexOf(".")
                );

                String nomeArquivo = UUID.randomUUID() + extensao;

                Path destino = pastaDestino.resolve(nomeArquivo);

                Files.copy(
                        arquivo.toPath(),
                        destino,
                        StandardCopyOption.REPLACE_EXISTING
                );

                caminhoFoto = "fotos/animais/" + nomeArquivo;

                Image imagem = new Image(destino.toUri().toString());

                imgFoto.setImage(imagem);

            } catch (IOException e) {

                mostrarAlerta(
                        Alert.AlertType.ERROR,
                        "Erro ao copiar a imagem."
                );

                e.printStackTrace();
            }
        }
    }


    @FXML
    public void cadastrarAnimal() {

        String nome = campoNomeAnimal.getText();
        String idadeTexto = campoIdadeAnimal.getText();
        String especieTexto = campoEspecie.getValue();
        String raca = campoRaca.getText();
        String porte = campoPorte.getValue();
        String sexo = campoSexo.getValue();
        String descricao = campoDescricao.getText();
        int idDoador = Sessao.getUsuarioLogado().getId();

        if (nome.isBlank() ||
                idadeTexto.isBlank() ||
                especieTexto == null ||
                raca.isBlank() ||
                porte == null ||
                sexo == null) {

            mostrarAlerta(
                    Alert.AlertType.WARNING,
                    "Preencha todos os campos obrigatórios."
            );

            return;
        }

        try {

            int idade = Integer.parseInt(idadeTexto);

            if (idade < 0) {

                mostrarAlerta(
                        Alert.AlertType.WARNING,
                        "A idade não pode ser negativa."
                );

                return;
            }

            Especie especie = Especie.valueOf(especieTexto);

            // Tratamento dos campos para o CSV
            nome = limpar(nome);
            raca = limpar(raca);
            porte = limpar(porte);
            sexo = limpar(sexo);
            descricao = limpar(descricao);

            Animal animal = new Animal(
                    nome,
                    idade,
                    0,
                    especie,
                    raca,
                    idDoador,
                    porte,
                    sexo,
                    StatusAnimal.DISPONIVEL,
                    caminhoFoto == null ? "" : caminhoFoto,
                    descricao
            );

            animaisDAO.inserir(animal);

            mostrarAlerta(
                    Alert.AlertType.INFORMATION,
                    "Animal cadastrado com sucesso!"
            );

            limparCampos();

        } catch (NumberFormatException e) {

            mostrarAlerta(
                    Alert.AlertType.WARNING,
                    "Informe uma idade válida."
            );

        } catch (IllegalArgumentException e) {

            mostrarAlerta(
                    Alert.AlertType.WARNING,
                    "Espécie ou dados inválidos."
            );

        } catch (IOException e) {

            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Erro ao salvar o animal."
            );

            e.printStackTrace();
        }
    }


    private String limpar(String texto) {

        if (texto == null) {
            return "";
        }

        return texto
                .replace(";", ",")
                .replace("\r", " ")
                .replace("\n", " ");
    }


    private void limparCampos() {

        campoNomeAnimal.clear();
        campoIdadeAnimal.clear();
        campoEspecie.setValue(null);
        campoRaca.clear();
        campoPorte.setValue(null);
        campoSexo.setValue(null);
        campoDescricao.clear();

        imgFoto.setImage(null);

        caminhoFoto = null;
    }


    private void mostrarAlerta(
            Alert.AlertType tipo,
            String mensagem) {

        Alert alerta = new Alert(tipo);

        alerta.setTitle("Cadastro de animal");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }
    @FXML
    private void voltarPagina() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ipet/ipet/view/perfil_doador.fxml"));
            Parent raiz = loader.load();
            btnVoltar.getScene().setRoot(raiz);
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível voltar para a tela inicial.");
            alerta.showAndWait();
        }
    }
}