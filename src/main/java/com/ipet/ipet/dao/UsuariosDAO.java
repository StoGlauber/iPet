package com.ipet.ipet.dao;
import java.io.*;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Iterator;
import java.util.stream.Collectors;

import com.ipet.ipet.model.*;

public class UsuariosDAO {
    private static final File ARQUIVO = new File("dados", "usuarios.csv");

    public static ArrayList<Usuario> carregarUsuario() throws IOException {
        ArrayList<Usuario> listaUsuario = new ArrayList<>();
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
                    int id = Integer.parseInt(campos[1]);
                    String cidade = campos[2].trim();
                    String estado = campos[3].trim();
                    String email = campos[4].trim();
                    String senha_hash = campos[5].trim();
                    String foto = campos[6].trim();
                    String tipos = campos[7].trim();
                    if (tipos.equals("ADOTANTE")) {
                        Usuario usuario = new UsuarioAdotante(nome, id, cidade, estado, email, senha_hash, foto);
                        listaUsuario.add(usuario);
                    } else if (tipos.equals("DOADOR")) {
                        Usuario usuario = new UsuarioDoador(nome, id, cidade, estado, email, senha_hash, foto);
                        listaUsuario.add(usuario);
                    }

                } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                    System.out.println("Linha " + numeroLinha + "inválida");
                }
            }
        }
        return listaUsuario;
    }

    public static void iniciarUsuariosCSV(){
        //bloco responsável por conferir se a pasta de persistencia exista
        //e caso não exista, cria a pasta dados e os arquivos usuários.csv e animais.csv
        File dados = new File("dados");
        File usuariosCSV = new File(dados, "usuarios.csv");

        System.out.println("A pasta existe?  " + dados.exists());
        if(!dados.exists()){
            dados.mkdir();
        }
        try {
            if (usuariosCSV.createNewFile()) {
                System.out.println("Arquivo criado em " + usuariosCSV.getPath());
            } else {
                System.out.println("o arquivo usuarios já existe");
            }
        } catch (IOException ex) {
            System.out.println("Erro em usuarios: " + ex.getMessage());
        }
    }

    public static void salvar( ArrayList<Usuario> listaUsuarios, File arquivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter((arquivo)))) {
            for (Usuario a : listaUsuarios) {
                bw.write(a.getNome() + ";" + a.getId() + ";" + a.getCidade() + ";" + a.getEstado() + ";" + a.getEmail() + ";" + a.getSenha_hash() + ";" + a.getFoto() + ";" + a.getTipo());
                bw.newLine();
            }
        }
    }

    public String limpar(String texto) {
        if(texto == null) return "";
        return texto.replace(";", ",").replace("\r", " ").replace("\n", " ");
    }

    public void inserir(Usuario a) throws IOException {
        ArrayList<Usuario> lista = carregarUsuario();
        int proximoId = lista.stream().mapToInt(Usuario::getId).max().orElse(0) + 1;
        a.setId(proximoId);
        lista.add(a);
        salvar(lista, ARQUIVO);
    }

    public void atualizar(Usuario atualizando) throws IOException{
        ArrayList<Usuario> lista = carregarUsuario();
        for(int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == atualizando.getId()){
                lista.set(i, atualizando);
                break;
            }
        }
        salvar(lista,ARQUIVO);
    }

    public void remover(int id) throws IOException{
        ArrayList<Usuario> lista = carregarUsuario();
        lista.removeIf(a -> a.getId() == id);
        salvar(lista, ARQUIVO);
    }

    public ArrayList<Usuario> listarTodos() throws IOException {
        return carregarUsuario();
    }

    public Optional<Usuario> buscarPorId(int id) throws IOException{
        return carregarUsuario().stream().filter(a -> a.getId() == id).findFirst();
    }

    public static Usuario buscarPorEmail(String email) throws IOException{
        for (Usuario usuario : carregarUsuario()) {
            if (usuario.getEmail().equals(email)) {
                return usuario;
            }
        }
        System.out.println("Nenhum usuario encontrado");
        return null;
    }


    public static void main(String[] args) throws IOException{
        iniciarUsuariosCSV();
        Usuario teste = new UsuarioDoador("Iharley", 1, "Tanhaçuquistão", "Bahia", "iharleyzinhoAcertinho@gmail.com","xxx", "foto");
        ArrayList<Usuario> usuarios = new ArrayList<>();
        usuarios.add(teste);
        salvar(usuarios, ARQUIVO);
    }


}