package com.ipet.ipet.dao;
import java.io.*;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Iterator;
import java.util.stream.Collectors;

import com.ipet.ipet.model.Animal;
import com.ipet.ipet.model.StatusAnimal;
import com.ipet.ipet.model.Especie;
import com.ipet.ipet.model.Usuario;

public class AnimaisDAO {
    private static final File ARQUIVO = new File("dados", "animais.csv");

    public static ArrayList<Animal> carregarAnimal() throws IOException {
        ArrayList<Animal> listaAnimais = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            int numeroLinha = 0;
            while((linha = br.readLine()) != null){
                numeroLinha ++;
                if(linha.isBlank()){
                    continue;
                }
                try {
                    String[] campos = linha.split(";", -1);
                    String nome = campos[0].trim();
                    int idAnimal = Integer.parseInt(campos[1]);
                    int idade = Integer.parseInt(campos[2]);
                    Especie especie = Especie.valueOf(campos[3]);
                    String raca = campos[4].trim();
                    int idDoador = Integer.parseInt(campos[5]);
                    String porte = campos[6].trim();
                    String sexo = campos[7].trim();
                    StatusAnimal status = StatusAnimal.valueOf(campos[8]);
                    String foto = campos[9].trim();
                    String descricao = campos[10].trim();
                    Animal animal = new Animal(nome, idAnimal, idade, especie, raca, idDoador, porte, sexo, status, foto, descricao);
                    listaAnimais.add(animal);
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                    System.out.println("Linha " + numeroLinha + "inválida");
                }
            }
        }
        return listaAnimais;
    }

    public static void iniciarAnimalCSV(){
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

    public static void salvar( ArrayList<Animal> listaAnimal, File arquivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter((arquivo)))) {
            for (Animal a : listaAnimal) {
                bw.write(a.getNome() + ";" + a.getIdAnimal() + ";" + a.getIdade() + ";" + a.getEspecie().name() + ";" + a.getRaca() + ";" + a.getIdDoador() + ";" + a.getPorte() + ";" + a.getSexo() + ";" + a.getStatus().name() + ";" + a.getFoto() + ";" + a.getDescricao());
                bw.newLine();
            }
        }
    }

    public String limpar(String texto) {
        if(texto == null) return "";
        return texto.replace(";", ",").replace("\r", " ").replace("\n", " ");
    }

    public void inserir(Animal a) throws IOException {
        ArrayList<Animal> lista = carregarAnimal();
        int proximoId = lista.stream().mapToInt(Animal::getIdAnimal).max().orElse(0) + 1;
        a.setIdAnimal(proximoId);
        lista.add(a);
        salvar(lista, ARQUIVO);
    }

    public void atualizar(Animal atualizando) throws IOException{
        ArrayList<Animal> lista = carregarAnimal();
        for(int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getIdAnimal() == atualizando.getIdAnimal()){
                lista.set(i, atualizando);
                break;
            }
        }
        salvar(lista,ARQUIVO);
    }

    public void remover(int idAnimal) throws IOException{
        ArrayList<Animal> lista = carregarAnimal();
        lista.removeIf(a -> a.getIdAnimal() == idAnimal);
        salvar(lista, ARQUIVO);
    }

    public ArrayList<Animal> listarTodos() throws IOException {
        return carregarAnimal();
    }

    public Optional<Animal> buscarPorId(int idAnimal) throws IOException{
        return carregarAnimal().stream().filter(a -> a.getIdAnimal() == idAnimal).findFirst();
    }

    public ArrayList<Animal> listarDisponiveis() throws IOException {
        return carregarAnimal().stream().filter(Animal::estaDisponivel).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Animal> listarPorDoador(int doadorId) throws IOException {
        return carregarAnimal().stream().filter(a -> a.getIdDoador() == doadorId).collect(Collectors.toCollection(ArrayList::new));
    }

    public static void main(String[] args) throws IOException{
        iniciarAnimalCSV();
        Animal teste = new Animal("garoa", 2, 1, Especie.GATO, "pelado",2, "Grande", "masculino", StatusAnimal.DISPONIVEL, "foto", "gente boa dms");
        ArrayList<Animal> animais = new ArrayList<>();
        animais.add(teste);
        File arquivo = new File("dados" + File.separator + "animais.csv");
        salvar(animais, arquivo);
    }


}