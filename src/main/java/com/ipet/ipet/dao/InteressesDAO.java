package com.ipet.ipet.dao;


import com.ipet.ipet.model.Interesse;
import com.ipet.ipet.model.StatusSolicitacao;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;


public class InteressesDAO {
    private static final File ARQUIVO = new File("dados", "interesses.csv");

    public static void iniciarInteressesCSV() {
        File dados = new File("dados");
        if (!dados.exists()) {
            dados.mkdir();
        }
        try {
            ARQUIVO.createNewFile();
        } catch (IOException ex) {
            System.out.println("Erro em interesses: " + ex.getMessage());
        }
    }

    public static ArrayList<Interesse> carregarInteresse() throws IOException {
        ArrayList<Interesse> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            int numeroLinha = 0;
            while ((linha = br.readLine()) != null) {
                numeroLinha++;
                if (linha.isBlank()) {
                    continue;
                }
                try {
                    String[] campos = linha.split(";", -1);
                    int id = Integer.parseInt(campos[0]);
                    int idAnimal = Integer.parseInt(campos[1]);
                    int idAdotante = Integer.parseInt(campos[2]);
                    int idDoador = Integer.parseInt(campos[3]);
                    StatusSolicitacao status = StatusSolicitacao.valueOf(campos[4]);
                    String mensagem = campos[5].trim();
                    LocalDateTime dataSolicitacao = LocalDateTime.parse(campos[6]);
                    LocalDateTime dataResposta = null;
                    if (!campos[7].isBlank()) {
                        dataResposta = LocalDateTime.parse(campos[7]);
                    }
                    lista.add(new Interesse(id, idAnimal, idAdotante, idDoador, status, mensagem, dataSolicitacao, dataResposta));
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                    System.out.println("Linha " + numeroLinha + " inválida");
                }
            }
        }
        return lista;
    }

    public static String limpar(String texto) {
        if (texto == null) return "";
        return texto.replace(";", ",").replace("\r", " ").replace("\n", " ");
    }

    public static void salvar(ArrayList<Interesse> lista, File arquivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo))) {
            for (Interesse i : lista) {
                String dataResposta = "";
                if (i.getDataResposta() != null) {
                    dataResposta = i.getDataResposta().toString();
                }
                bw.write(i.getId() + ";" + i.getIdAnimal() + ";" + i.getIdAdotante() + ";" + i.getIdDoador() + ";" + i.getStatus().name() + ";" + limpar(i.getMensagem()) + ";" + i.getDataSolicitacao().toString() + ";" + dataResposta);
                bw.newLine();
            }
        }
    }

    public static void inserir(Interesse i) throws IOException {
        ArrayList<Interesse> lista = carregarInteresse();
        int proximoId = lista.stream().mapToInt(Interesse::getId).max().orElse(0) + 1;
        i.setId(proximoId);
        lista.add(i);
        salvar(lista, ARQUIVO);
    }

    public static void atualizar(Interesse atualizando) throws IOException {
        ArrayList<Interesse> lista = carregarInteresse();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == atualizando.getId()) {
                lista.set(i, atualizando);
                break;
            }
        }
        salvar(lista, ARQUIVO);
    }

    public static Optional<Interesse> buscarPorId(int id) throws IOException {
        return carregarInteresse().stream().filter(i -> i.getId() == id).findFirst();
    }

    public static ArrayList<Interesse> listarPorAdotante(int idAdotante) throws IOException {
        return carregarInteresse().stream().filter(i -> i.getIdAdotante() == idAdotante).collect(Collectors.toCollection(ArrayList::new));
    }

    public static ArrayList<Interesse> listarPorDoador(int idDoador) throws IOException {
        return carregarInteresse().stream().filter(i -> i.getIdDoador() == idDoador).collect(Collectors.toCollection(ArrayList::new));
    }

    public static boolean existePendente(int idAnimal, int idAdotante) throws IOException {
        return carregarInteresse().stream().anyMatch(i -> i.getIdAnimal() == idAnimal && i.getIdAdotante() == idAdotante && i.getStatus() == StatusSolicitacao.PENDENTE);
    }

    public static void recusarPendentesDoAnimal(int idAnimal) throws IOException {
        ArrayList<Interesse> lista = carregarInteresse();
        for (Interesse i : lista) {
            if (i.getIdAnimal() == idAnimal && i.getStatus() == StatusSolicitacao.PENDENTE) {
                i.recusar();
            }
        }
        salvar(lista, ARQUIVO);
    }
    public static void removerPorAnimal(int idAnimal) throws IOException {
        ArrayList<Interesse> lista = carregarInteresse();
        lista.removeIf(i -> i.getIdAnimal() == idAnimal);
        salvar(lista, ARQUIVO);
    }
}

