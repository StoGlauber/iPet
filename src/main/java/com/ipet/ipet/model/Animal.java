package com.ipet.ipet.model;

public class Animal {
    private String nome;  //c1
    private int idAnimal;  //c2
    private int idade;  //c3
    private Especie especie;  //c4
    private String raca;  //c5
    private int idDoador;  //c6
    private String porte;  //c7
    private String sexo;  //c8
    private String descricao;  //c9
    private StatusAnimal status;
    private String foto;

    public Animal(String nome, int idade, Especie especie, String raca, int idDoador, String porte, String sexo, String descricao, StatusAnimal status, String foto){
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
        this.raca = raca;
        this.idDoador = idDoador;
        this.porte = porte;
        this.sexo = sexo;
        this.descricao = descricao;
        this.status = status;
        this.foto = foto;
    }

    public String getNome() {
        return nome;
    }

    public int getIdAnimal() {
        return idAnimal;
    }

    public int getIdade() {
        return idade;
    }

    public Especie getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdDoador() {
        return idDoador;
    }

    public String getPorte() {
        return porte;
    }

    public String getSexo() {
        return sexo;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusAnimal getStatus() {
        return status;
    }

    public String getFoto() {
        return foto;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdAnimal(int idAnimal) {
        this.idAnimal = idAnimal;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public void setIdDoador(int idDoador) {
        this.idDoador = idDoador;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setStatus(StatusAnimal status) {
        this.status = status;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
    @Override
    public String toString() {

        return "Anima:\n ID: " + idAnimal + "\nStatus: " + status;
    }

    @Override
    public boolean equals(Object objeto) {
        if(!(objeto instanceof Animal)){
            return false;
        }
        Animal outro = (Animal) objeto;
        return idAnimal == outro.idAnimal;
    }

}