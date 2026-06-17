package com.example.model.renda;

import com.example.model.Renda;

public class Bonus extends Renda{
    private String motivo;

    // CONSTRUTORES
    public Bonus(){super();}
    public Bonus(String descricao, double valor, String data, int idRenda, String motivo) {
        super(descricao, valor, data, idRenda);
        this.motivo = motivo;
    }

    // GETTERS E SETTERS
    public void setMotivo(String motivo) {this.motivo = motivo;}
    public String getMotivo() {return motivo;}

    // MÉTODOS
    @Override
    public double getValorEfetivo() {
        return getValor();
    }   

    // toString
    @Override
    public String toString() {
        return "Bonus{" +
                "ID: " + getIdRenda() +
                ", Descrição: '" + getDescricao() + '\'' +
                ", Valor: " + getValor() +
                ", Motivo: '" + motivo + '\'' +
                '}';
    }
}