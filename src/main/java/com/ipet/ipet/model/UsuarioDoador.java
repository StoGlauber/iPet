package com.ipet.ipet.model;

public class UsuarioDoador extends Usuario{
    public UsuarioDoador(String nome, String cidade, String estado, String email, String senha_hash, String foto){
        super(nome, cidade, estado, email, senha_hash, foto);
    }
    @Override
    public String getTipo() {
        return "DOADOR";
    }

}
