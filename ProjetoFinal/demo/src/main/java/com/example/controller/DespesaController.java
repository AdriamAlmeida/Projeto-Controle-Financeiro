package com.example.controller;

import com.example.model.dao.DespesaDAO;
import java.util.ArrayList;
import java.util.Scanner;

public class DespesaController {

    private Scanner scanner;
    private DespesaDAO despesaDAO;

    // Construtor
    public DespesaController() {
        this.scanner = new Scanner(System.in);
        this.despesaDAO = new DespesaDAO();
    }

    // Método para cadastrar uma despesa
    public void cadastrarDespesa(int idUsuario) {

        System.out.println("\n--- CADASTRAR DESPESA ---");

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine(); // limpa o buffer do scanner

        System.out.print("Data (AAAA-MM-DD): ");
        String data = scanner.nextLine();

        String menu = "Periodicidade:" 
                + "\n1 - Diária" 
                + "\n2 - Semanal" 
                + "\n3 - Mensal" 
                + "\n4 - Anual" 
                + "\nEscolha: ";
        System.out.print(menu);

        int opcao = scanner.nextInt();
        scanner.nextLine(); // limpa o buffer do scanner

        // Converte a opcao escolhida para o texto da periodicidade
        String periodicidade = "";

        switch (opcao) {
            case 1:
                periodicidade = "DIÁRIA";
                break;
            case 2:
                periodicidade = "SEMANAL";
                break;
            case 3:
                periodicidade = "MENSAL";
                break;
            case 4:
                periodicidade = "ANUAL";
                break;
            default:
                System.out.println("Opção inválida!");
                break;
        }

        // Salva a despesa no banco
        despesaDAO.cadastrar(descricao, valor, data, periodicidade, idUsuario);
    }

    // Método para listar todas as despesas do usuário
    public void listarDespesas(int idUsuario) {

        System.out.println("\n--- SUAS DESPESAS ---");

        // Busca todas as despesas do usuário no banco
        ArrayList<String> despesas = despesaDAO.listarPorUsuario(idUsuario);

        // Verifica se o usuário tem alguma despesa cadastrada
        if (despesas.isEmpty()) {
            System.out.println("Nenhuma despesa cadastrada!");
        } else {
            // Percorre a lista e mostra cada despesa
            for (String despesa : despesas) {
                System.out.println(despesa);
                System.out.println("---");
            }
        }
    }

    // Método para calcular o total de despesas do usuário
    public double calcularTotalDespesas(int idUsuario) {
        return despesaDAO.somarDespesas(idUsuario);
    }
}