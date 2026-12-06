package com.ipet.ipet.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class PerfilDoadorController {
    @FXML
    private Button botaoCadastrarAnimal;
    @FXML
     public void cadastrarAnimal(ActionEvent event) {
        try{
            FXMLLoader carregarFXML = new FXMLLoader( //cria objeto da classe fxmlloader que guarda o fxml
                    getClass().getResource("src/main/resources/com/ipet/ipet/view/cadastro_animal.fxml") //getClass retorna a classe atual, get Resource busca um recursi dentro do projeto
            );
            Parent raiz  = carregarFXML.load(); //Parent é a classe que guarda elemento capaz de conter outros elementos (filhos) no javafx
            //o load() lê o fxml e carrega a hierarquia de todos os elementos graficos. raiz recebe o AnchorPane (subclasse de Parent) nesse caso, elemento que contem todos os outros. o fxml exige q o arquivo siga esse formato (apenas um elemento principal q contem todos os outros por isso o raiz sempre recebe o elemento principal).

            botaoCadastrarAnimal.getScene().setRoot(raiz); //o getscene() retorna a cena de um elemento, nesse caso do Button botao...Animal
            //uma scene é o conteudo visual de uma janela do javafx.
            //o setRoot atribui o elemento raiz de uma scene. como cada scene so tem um root, ele é substituido pelo Parent raiz.
            //Stage é uma janela, Scene é o conteudo visual de uma janela

        } catch (IOException e){ //exceção de entrada/saida - i/o (ler e gravar arquivos, diretorios etc)
            Alert alerta = new Alert(Alert.AlertType.ERROR); //AlertType é um enum q contem tipos de alerta
            alerta.setHeaderText(null); //setheadertext(string headertext)
            alerta.setContentText("Não foi possível ir para a tela de cadastro de animais.");
            alerta.showAndWait(); //mostra o dialogo e espera o usuario responder
        }

    }
}
