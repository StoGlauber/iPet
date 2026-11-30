package com.ipet.ipet.dao;
import java.io.File;
import java.io.IOException;

public class ArmazenamentoCSV {
    public static void main(String[] args){
        //bloco responsável por conferir se a pasta de persistencia exista
        //e caso não exista, cria a pasta dados e os arquivos usuários.csv e animais.csv
        File dados = new File("dados");
        File usuariosCSV = new File(dados, "usuarios.csv");
        File animaisCSV = new File(dados, "animais.csv");

        System.out.println("A pasta existe?  " + dados.exists());
        if(!dados.exists()){
            dados.mkdir();
        }
        try {
            if (usuariosCSV.createNewFile()){
                System.out.println("Usuários criado em: " + usuariosCSV.getPath());
            } else {
                System.out.println("o arquivo usuarios já existe");
            }
        } catch (IOException ex) {
            System.out.println("Erro em usuarios" + ex.getMessage());
        }

        try {
            if (animaisCSV.createNewFile()) {
                System.out.println("Arquivo criado em " + animaisCSV.getPath());
            } else {
                System.out.println("o arquivo animais já existe");
            }
        } catch (IOException ex) {
            System.out.println("Erro em animais: " + ex.getMessage());
        }
    }
}