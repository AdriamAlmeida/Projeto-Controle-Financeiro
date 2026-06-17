package com.example.controller;

import com.example.Usuario;
import com.example.model.dao.UsuarioDAO;

import java.util.ArrayList;
import java.util.Scanner;

public class LoginController {

    private Scanner scanner;
    private UsuarioDAO usuarioDAO;

    // Construtor
    public LoginController() {
        this.scanner = new Scanner(System.in);
        this.usuarioDAO = new UsuarioDAO();
    }

    // Método principal do login - tenta até 3 vezes
    public Usuario fazerLogin() {

        System.out.println("\n--- LOGIN ---");
        System.out.print("Email: ");
        String email = scanner.nextLine();

        // Verifica se o usuário existe no banco
        Usuario usuario = usuarioDAO.buscarPorEmail(email);

        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return null;
        }

        // Tenta a senha até 3 vezes
        int tentativas = 0;

        while (tentativas < 3) {

            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            if (senha.equals(usuario.getSenha())) {
                // Senha correta
                System.out.println("\nBem vindo, " + usuario.getNome() + "!");
                return usuario;
            } else {
                // Senha errada
                tentativas++;
                int tentativasRestantes = 3 - tentativas;

                if (tentativasRestantes > 0) {
                    System.out.println("Senha incorreta! Você tem mais " + tentativasRestantes + " tentativa(s).");
                }
            }
        }

        // Errou 3 vezes - precisa criar nova senha
        System.out.println("\nVocê errou a senha 3 vezes!");
        System.out.println("Você precisará criar uma nova senha.");
        criarNovaSenha(usuario);
        return null;
    }

    // Método para criar uma nova senha
    public void criarNovaSenha(Usuario usuario) {

        System.out.println("\n--- CRIAR NOVA SENHA ---");

        // Busca as últimas 3 senhas do usuário
        ArrayList<String> ultimasSenhas = usuarioDAO.buscarUltimasSenhas(usuario.getIdUsuario());

        boolean senhaValida = false;

        while (!senhaValida) {

            System.out.print("Digite a nova senha: ");
            String novaSenha = scanner.nextLine();

            // Verifica se a nova senha é diferente das 3 últimas
            if (ultimasSenhas.contains(novaSenha)) {
                System.out.println("Essa senha já foi usada recentemente! Digite uma senha diferente.");
            } else {
                // Salva a senha antiga no histórico
                usuarioDAO.salvarHistoricoSenha(usuario.getIdUsuario(), usuario.getSenha());

                // Atualiza a senha no banco
                usuarioDAO.atualizarSenha(usuario.getIdUsuario(), novaSenha);

                System.out.println("Senha alterada com sucesso! Faça login novamente.");
                senhaValida = true;
            }
        }
    }

    // Método para cadastrar um novo usuário
    public void cadastrarUsuario() {

        System.out.println("\n--- CADASTRO DE USUÁRIO ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        // Pega a data atual do sistema
        String dataCadastro = java.time.LocalDate.now().toString();

        // Cria e salva o usuário no banco
        Usuario novoUsuario = new Usuario(nome, email, senha, 0, dataCadastro);
        usuarioDAO.cadastrar(novoUsuario);

        // Salva a senha inicial no histórico
        Usuario usuarioCadastrado = usuarioDAO.buscarPorEmail(email);
        if (usuarioCadastrado != null) {
            usuarioDAO.salvarHistoricoSenha(usuarioCadastrado.getIdUsuario(), senha);
        }

        System.out.println("Usuário cadastrado com sucesso! Faça login.");
    }
}