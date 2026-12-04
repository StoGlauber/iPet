package com.ipet.ipet.model;

public class UsuarioDoador extends Usuario{
    private final String TIPO = "DOADOR";
    public UsuarioDoador(String nome, int id, String cidade, String estado, String email, String senha_hash, String foto){
        super(nome, id, cidade, estado, email, senha_hash, foto);
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

}
