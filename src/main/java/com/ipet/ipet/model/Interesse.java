package com.ipet.ipet.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Interesse {
    private int id;
    private int idAnimal;
    private int idAdotante;
    private int idDoador;
    private StatusSolicitacao status;
    private String mensagem;// Opicional para o adotante.
    private LocalDateTime dataResposta;
    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public Interesse(int idAnimal, int idAdotante, int idDoador, String mensagem) {
        this.idAnimal = idAnimal;
        this.idAdotante = idAdotante;
        this.idDoador = idDoador;
        this.mensagem = mensagem;
        this.status = StatusSolicitacao.PENDENTE;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(int idAnimal) {
        this.idAnimal = idAnimal;
    }

    public int getIdAdotante() {
        return idAdotante;
    }

    public void setIdAdotante(int idAdotante) {
        this.idAdotante = idAdotante;
    }

    public int getIdDoador() {
        return idDoador;
    }

    public void setIdDoador(int idDoador) {
        this.idDoador = idDoador;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }

    public void setStatus(StatusSolicitacao status) {
        this.status = status;
    }

    public String getMensagem() {
        return mensagem;
    }

    @Override
    public String toString() {

        return "Solicitação\n ID: " + id +"\nAnimal de ID" + idAnimal + "\nStatus: " + status;
    }

    @Override
    public boolean equals(Object objeto) {
        if(!(objeto instanceof Interesse) && id == 0){
            return false;
        }
        Interesse outro = (Interesse) objeto;
        return id == outro.id;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public void aprovar(){
        if(status != StatusSolicitacao.PENDENTE){
            throw new IllegalStateException("Não é possivel aprovar uma solicitação se ela entiver pendente");
        }
        status = StatusSolicitacao.APROVADA;
        dataResposta.now();

    }

    public void recusar(){
        if(status != StatusSolicitacao.PENDENTE){
            throw new IllegalStateException("Não é possivel recusar uma solicitação se ela entiver pendente");
        }
        status = StatusSolicitacao.RECUSADA;
        dataResposta.now();
    }

    public void cancelar(){
        if(status != StatusSolicitacao.PENDENTE){
            throw new IllegalStateException("Não é possivel cancelar uma solicitação se ela entiver pendente");
        }
        status = StatusSolicitacao.CANCELADA;
        dataResposta.now();
    }

}