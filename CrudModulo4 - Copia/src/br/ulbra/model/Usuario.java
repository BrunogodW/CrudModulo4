package br.ulbra.model;

public class Usuario {

    private int id;
    private String nome;
    private String login;
    private String senha;
    private Boolean ativo;

    public Usuario() {
    }

    public Usuario(int id, String nome, String login, String senha, Boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.ativo = ativo;
    }

    public Usuario(int id, String nome, String login, Boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.ativo = ativo;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String toString() {
        return "Cod " + id + "nome:" + nome + "login:" + login + "senha:" + senha;
    }
}
