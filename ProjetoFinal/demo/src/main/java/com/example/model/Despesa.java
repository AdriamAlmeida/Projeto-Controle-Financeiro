package com.example.model;

public abstract class Despesa {
    private int idDespesa;
    private String descricao;
    private double valor;
    private String dataRegistro;
    private PeriodicidadeTipo periodicidade;

    // CONSTRUTORES
    public Despesa() {}
    public Despesa(int id, String descricao, double valor, String dataRegistro, PeriodicidadeTipo periodicidade) {
        this.idDespesa = id;
        this.descricao = descricao;
        this.valor = valor;
        this.dataRegistro = dataRegistro;
        this.periodicidade = periodicidade;
    }

    // GETTERS E SETTERS
    public void setIdDespesa(int id) {this.idDespesa = id;}
    public int getIdDespesa() {return idDespesa;}

    public void setDescricao(String descricao) {this.descricao = descricao;}
    public String getDescricao() {return descricao;}

    public void setValor(double valor) {this.valor = valor;}
    public double getValor() {return valor;}

    public void setDataRegistro(String dataRegistro) {this.dataRegistro = dataRegistro;}
    public String getDataRegistro() {return dataRegistro;}

    public void setPeriodicidade(PeriodicidadeTipo periodicidade) {this.periodicidade = periodicidade;}
    public PeriodicidadeTipo getPeriodicidade() {return periodicidade;}

    // MÉTODOS
    public abstract double getValorMensalizado();

    // toString
    @Override
    public String toString() {
        return "Despesa{" +
                "ID: " + idDespesa +
                ", Descrição: '" + descricao + '\'' +
                ", Valor: " + valor +
                ", Data de Registro: '" + dataRegistro + '\'' +
                ", Periodicidade: " + periodicidade +
                '}';
    }
}