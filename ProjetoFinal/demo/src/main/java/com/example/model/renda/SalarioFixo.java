package com.example.model.renda;

import com.example.model.Renda;

public class SalarioFixo extends Renda {
    private int mesReferencia;
    private int anoReferencia;

    // CONSTRUTORES
    public SalarioFixo() {super();}
    public SalarioFixo(String descricao, double valor, String data, int idRenda, int mesReferencia, int anoReferencia) {
        super(descricao, valor, data, idRenda);
        this.mesReferencia = mesReferencia;
        this.anoReferencia = anoReferencia;
    }

    // GETTERS E SETTERS
    public void setMesReferencia(int mesReferencia) {this.mesReferencia = mesReferencia;}
    public int getMesReferencia() {return mesReferencia;}

    public void setAnoReferencia(int anoReferencia) {this.anoReferencia = anoReferencia;}
    public int getAnoReferencia() {return anoReferencia;}

    // MÉTODOS
    @Override
    public double getValorEfetivo() {
        return getValor();
    }

    //toString
    @Override
    public String toString() {
        return "SalarioFixo{" +
                "ID: " + getIdRenda() +
                ", Descrição: '" + getDescricao() + '\'' +
                ", Valor: " + getValor() +
                ", Mês de Referência: " + mesReferencia +
                ", Ano de Referência: " + anoReferencia +
                '}';
    }
}