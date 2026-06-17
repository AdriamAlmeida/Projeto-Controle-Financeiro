package com.example;

public class Usuario {
    private String nome;
    private String email;
    private String senha;
    private int idUsuario;
    private String dataCadastro;

    // CONSTRUTORES
    public Usuario() {}
    public Usuario(String nome, String email, String senha, int idUsuario, String dataCadastro) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.idUsuario = idUsuario;
        this.dataCadastro = dataCadastro;
    }

    // GETTERS E SETTERS
    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getSenha() {return senha;}
    public void setSenha(String senha) {this.senha = senha;}
    
    public int getIdUsuario() {return idUsuario;}
    public void setIdUsuario(int idUsuario) {this.idUsuario = idUsuario;}

    public String getDataCadastro() {return dataCadastro;}
    public void setDataCadastro(String dataCadastro) {this.dataCadastro = dataCadastro;}

    // ToString
    @Override
    public String toString() {
        return "Usuario [Nome: " + nome 
             + ", Email: " + email 
             + ", Senha: ****" 
             + ", ID Usuario: " + idUsuario
             + ", Data de Cadastro: " + dataCadastro + "]";
    }

}