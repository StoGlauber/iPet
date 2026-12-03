/*package com.ipet.ipet.dao;
import java.io.*;
import java.util.ArrayList;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.Usuario;

public class ArmazenamentoCSV {

    public static ArrayList<Animal> carregarAnimal(File arquivo) throws IOException {
        ArrayList<Animal> listaAnimais = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            int numeroLinha = 0;
            while((linha = br.readLine()) != null){
                numeroLinha ++;
                try {
                    String[] campos = linha.split(";");
                    String nome = campos[0];
                    int idAnimal = Integer.parseInt(campos[1]);
                    int idade = Integer.parseInt(campos[2]);
                    String especie = campos[3];
                    String raca = campos[4];
                    int idDoador = Integer.parseInt(campos[5]);
                    String porte = campos[6];
                    String sexo = campos[7];
                    String status = campos[9];
                    String foto = campos[10];
                    String descricao = campos[8];
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                    System.out.println("Linha " + numeroLinha + "inválida");
                }
            }
        }
        return listaAnimais;
    }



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
}*/