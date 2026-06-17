package com.example.controller;

public class RelatorioController {

    private RendaController rendaController;
    private DespesaController despesaController;

    // Construtor
    public RelatorioController() {
        this.rendaController = new RendaController();
        this.despesaController = new DespesaController();
    }

    // Método para exibir o relatório de saldo do usuário
    public void exibirRelatorio(int idUsuario) {

        System.out.println("\n--- RELATÓRIO DE SALDO ---");

        // Calcula o total de rendas do usuário
        // Esse cálculo usa polimorfismo no RendaController
        double totalRendas = rendaController.calcularTotalRendas(idUsuario);

        // Calcula o total de despesas do usuário
        double totalDespesas = despesaController.calcularTotalDespesas(idUsuario);

        // Calcula o saldo final
        double saldo = totalRendas - totalDespesas;

        // Exibe o relatório
        System.out.println("Total de Rendas:   R$ " + totalRendas);
        System.out.println("Total de Despesas: R$ " + totalDespesas);
        System.out.println("Saldo Final:       R$ " + saldo);

        // Mostra a situação financeira do usuário
        if (saldo >= 0) {
            System.out.println("Situção: Positiva!");
        } else {
            System.out.println("Situação: Negativa! Suas despesas estão maiores que suas rendas.");
        }
    }
}