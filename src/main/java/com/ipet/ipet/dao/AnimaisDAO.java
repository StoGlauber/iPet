package com.ipet.ipet.dao;
import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.StatusAnimal;
import com.ipet.ipet.model.Especie;
import com.ipet.ipet.model.Usuario;

public class AnimaisDAO {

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
                    String status = campos[8];
                    String foto = campos[9];
                    String descricao = campos[10];
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                    System.out.println("Linha " + numeroLinha + "inválida");
                }
            }
        }
        return listaAnimais;
    }

    public void iniciarAnimalCSV(){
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
            if (animaisCSV.createNewFile()) {
                System.out.println("Arquivo criado em " + animaisCSV.getPath());
            } else {
                System.out.println("o arquivo animais já existe");
            }
        } catch (IOException ex) {
            System.out.println("Erro em animais: " + ex.getMessage());
        }
    }

    public static void salvar(ArrayList<Animal> listaAnimal, File arquivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter((arquivo)))) {
            for (Animal a : listaAnimal) {
                bw.write(a.getNome() + ";" + a.getIdAnimal() + ";" + a.getIdade() + ";" + a.getEspecie().name() + ";" + a.getRaca() + ";" + a.getIdDoador() + ";" + a.getPorte() + ";" + a.getSexo() + ";" + a.getStatus().name() + ";" + a.getFoto() + ";" + a.getDescricao());
                bw.newLine();
            }
        }
    }

    public static void main(String[] args) throws IOException{
        Animal teste = new Animal("garoa", 2, 1, Especie.GATO, "pelado",2, "Grande", "masculino", "gente boa dms", StatusAnimal.DISPONIVEL, "foto");
        ArrayList<Animal> animais = new ArrayList<>();
        animais.add(teste);
        File arquivo = new File("dados" + File.separator + "animais.csv");
        salvar(animais, arquivo);
    }




}