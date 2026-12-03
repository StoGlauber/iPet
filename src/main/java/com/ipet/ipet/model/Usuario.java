package com.ipet.ipet.model;

public abstract class Usuario {
    private String nome; //coluna 1
    private int id; //coluna 2
    private String cidade;  //coluna 3
    private String estado;  //coluna 4
    private String email;  //coluna 5
    private String senha_hash;  //coluna 6
    private String foto;  //coluna 7

    public Usuario(String nome, int id, String cidade, String estado, String email, String senha_hash, String foto) {
        this.nome = nome;
        this.id = id;
        this.cidade = cidade;
        this.estado = estado;
        this.email = email;
        this.senha_hash = senha_hash;
        this.foto = foto;
    }


    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha_hash() {
        return senha_hash;
    }

    public String getFoto() {
        return foto;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha_hash(String senha_hash) {
        this.senha_hash = senha_hash;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return nome + "(" + email + ")";
    }

    @Override
    public boolean equals(Object objeto) {
        if (!(objeto instanceof Usuario) && id == 0) {
            return false;
        }
        Usuario outro = (Usuario) objeto;
        return id == outro.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

}