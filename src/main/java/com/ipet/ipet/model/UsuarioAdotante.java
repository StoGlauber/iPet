package com.ipet.ipet.model;

public class UsuarioAdotante extends Usuario {
    private final String TIPO = "ADOTANTE";
    public UsuarioAdotante(String nome, int id, String cidade, String estado, String email, String senha_hash, String foto) {
        super(nome, id, cidade, estado, email, senha_hash, foto);
    }
    @Override
    public String getTipo() {
        return TIPO;
    }
}
