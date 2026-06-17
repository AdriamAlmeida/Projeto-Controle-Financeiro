package com.example.controller;

import com.example.model.Renda;
import com.example.model.renda.SalarioFixo;
import com.example.model.renda.Bonus;
import com.example.model.renda.Desconto;
import com.example.model.dao.RendaDAO;

import java.util.ArrayList;
import java.util.Scanner;

public class RendaController {

    private Scanner scanner;
    private RendaDAO rendaDAO;

    // Construtor
    public RendaController() {
        this.scanner = new Scanner(System.in);
        this.rendaDAO = new RendaDAO();
    }

    // Método para cadastrar uma renda
    public void cadastrarRenda(int idUsuario) {
        String menu = "\n--- CADASTRAR RENDA ---\n" +
                "Tipo de renda:\n" +
                "1 - Salário Fixo\n" +
                "2 - Bônus\n" +
                "3 - Desconto\n" +
                "Escolha: ";
        System.out.print(menu);

        int tipo = scanner.nextInt();
        scanner.nextLine(); // limpa o buffer do scanner

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine(); // limpa o buffer do scanner

        System.out.print("Data (AAAA-MM-DD): ");
        String data = scanner.nextLine();

        // Verifica qual tipo de renda o usuário escolheu
        switch (tipo) {

            case 1:
                System.out.print("Mês de referência: ");
                int mes = scanner.nextInt();

                System.out.print("Ano de referência: ");
                int ano = scanner.nextInt();
                scanner.nextLine(); // limpa o buffer do scanner

                // Cria o objeto SalarioFixo e salva no banco
                SalarioFixo salario = new SalarioFixo(descricao, valor, data, 0, mes, ano);
                rendaDAO.cadastrarSalarioFixo(salario, idUsuario);
                break;

            case 2:
                System.out.print("Motivo do bônus: ");
                String motivo2 = scanner.nextLine();

                // Cria o objeto Bonus e salva no banco
                Bonus bonus = new Bonus(descricao, valor, data, 0, motivo2);
                rendaDAO.cadastrarBonus(bonus, idUsuario);
                break;

            case 3:
                System.out.print("Motivo do desconto: ");
                String motivo3 = scanner.nextLine();

                // Cria o objeto Desconto e salva no banco
                Desconto desconto = new Desconto(descricao, valor, data, 0, motivo3);
                rendaDAO.cadastrarDesconto(desconto, idUsuario);
                break;

            default:
                System.out.println("Opcao inválida!");
                break;
        }
    }

    // Método para listar todas as rendas do usuário
    public void listarRendas(int idUsuario) {

        System.out.println("\n--- SUAS RENDAS ---");

        // Busca todas as rendas do usuário no banco
        ArrayList<Renda> rendas = rendaDAO.listarPorUsuario(idUsuario);

        // Verifica se o usuário tem alguma renda cadastrada
        if (rendas.isEmpty()) {
            System.out.println("Nenhuma renda cadastrada!");
        } else {
            // Percorre a lista e mostra cada renda
            for (Renda renda : rendas) {
                System.out.println(renda.toString());
                System.out.println("---");
            }
        }
    }

    // Método para calcular o total de rendas do usuário
    // Esse método usa polimorfismo - chama getValorEfetivo() de cada subclasse
    public double calcularTotalRendas(int idUsuario) {

        // Busca todas as rendas do usuário
        ArrayList<Renda> rendas = rendaDAO.listarPorUsuario(idUsuario);

        double total = 0;

        // Para cada renda, chama getValorEfetivo()
        // O Java automaticamente chama o método certo de cada subclasse
        // SalarioFixo retorna o valor positivo
        // Bonus retorna o valor positivo
        // Desconto retorna o valor negativo
        for (Renda renda : rendas) {
            total += renda.getValorEfetivo();
        }

        return total;
    }
}