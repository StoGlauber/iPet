package com.ipet.ipet.model;

public class UsuarioAdotante extends Usuario {
    public UsuarioAdotante(String nome, String cidade, String estado, String email, String senha_hash, String foto) {
        super(nome, cidade, estado, email, senha_hash, foto);
    }
    @Override
    public String getTipo() {
        return "ADOTANTE";
    }
}
