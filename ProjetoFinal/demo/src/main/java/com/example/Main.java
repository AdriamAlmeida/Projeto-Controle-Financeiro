package com.example;

import com.example.controller.LoginController;
import com.example.controller.RendaController;
import com.example.controller.DespesaController;
import com.example.controller.RelatorioController;
import java.util.Scanner;

public class Main {

    // Scanner para ler o que o usuário digita no terminal
    static Scanner scanner = new Scanner(System.in);

    // Cada controller é responsável por uma parte do sistema
    static LoginController loginController = new LoginController();
    static RendaController rendaController = new RendaController();
    static DespesaController despesaController = new DespesaController();
    static RelatorioController relatorioController = new RelatorioController();

    // Guarda o usuário que está logado no momento
    // Começa como null pois ninguém está logado ainda
    static Usuario usuarioLogado = null;

    // Método principal - ponto de entrada do programa
    public static void main(String[] args) {
        telaInicial();
    }

    // ==================== TELA INICIAL ====================
    // Primeira tela que o usuário vê ao abrir o sistema

    public static void telaInicial() {
        String menu = "\n=================================\n" +
                "  BEM VINDO AO CONTROLE FINANCEIRO\n" +
                "=================================\n" +
                "1 - Fazer Login\n" +
                "2 - Cadastrar novo usuario\n" +
                "0 - Sair do sistema\n" +
                "Escolha uma opcao: ";
        System.out.print(menu);

        // Le a opcao digitada pelo usuario
        int opcao = scanner.nextInt();
        scanner.nextLine(); // limpa o enter que fica no buffer apos nextInt()

        switch (opcao) {

            case 1:
                // Chama o login e guarda o usuario que foi retornado
                // Se o login der certo, fazerLogin() retorna o usuario
                // Se der errado, retorna null
                usuarioLogado = loginController.fazerLogin();

                if (usuarioLogado != null) {
                    // Login bem sucedido - abre o menu principal
                    menuPrincipal();
                } else {
                    // Login falhou - volta para a tela inicial
                    telaInicial();
                }
                break;

            case 2:
                // Cadastra um novo usuario e volta para a tela inicial
                loginController.cadastrarUsuario();
                telaInicial();
                break;

            case 0:
                // Encerra o programa
                System.out.println("Encerrando o sistema. Ate logo!");
                break;

            default:
                // Opcao digitada nao existe
                System.out.println("Opcao invalida! Tente novamente.");
                telaInicial();
                break;
        }
    }

    // ==================== MENU PRINCIPAL ====================
    // Menu que aparece após o login bem sucedido

    public static void menuPrincipal() {
        String menu = "\n=================================\n" +
                    "         MENU PRINCIPAL\n" +
                    "=================================\n" +
                    "1 - Cadastrar Renda\n" +
                    "2 - Cadastrar Despesa\n" +
                    "3 - Listar minhas Rendas\n" +
                    "4 - Listar minhas Despesas\n" +
                    "5 - Ver Relatorio de Saldo\n" +
                    "0 - Sair\n" +
                    "Escolha uma opcao: ";
        System.out.print(menu);

        // Le a opcao digitada pelo usuario
        int opcao = scanner.nextInt();
        scanner.nextLine(); // limpa o buffer do scanner

        switch (opcao) {

            case 1:
                // Cadastra uma renda para o usuario logado
                // Passa o id do usuario para saber de quem é a renda
                rendaController.cadastrarRenda(usuarioLogado.getIdUsuario());
                menuPrincipal(); // volta para o menu depois de cadastrar
                break;

            case 2:
                // Cadastra uma despesa para o usuario logado
                despesaController.cadastrarDespesa(usuarioLogado.getIdUsuario());
                menuPrincipal(); // volta para o menu depois de cadastrar
                break;

            case 3:
                // Lista todas as rendas do usuario logado
                rendaController.listarRendas(usuarioLogado.getIdUsuario());
                menuPrincipal(); // volta para o menu depois de listar
                break;

            case 4:
                // Lista todas as despesas do usuario logado
                despesaController.listarDespesas(usuarioLogado.getIdUsuario());
                menuPrincipal(); // volta para o menu depois de listar
                break;

            case 5:
                // Exibe o relatorio de saldo do usuario logado
                relatorioController.exibirRelatorio(usuarioLogado.getIdUsuario());
                menuPrincipal(); // volta para o menu depois do relatorio
                break;

            case 0:
                // Desloga o usuario e volta para a tela inicial
                System.out.println("Saindo...");
                usuarioLogado = null; // limpa o usuario logado
                telaInicial();
                break;

            default:
                // Opcao digitada nao existe
                System.out.println("Opcao invalida! Tente novamente.");
                menuPrincipal();
                break;
        }
    }
}