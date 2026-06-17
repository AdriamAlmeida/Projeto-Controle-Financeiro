package com.example.model.dao;

import com.example.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UsuarioDAO {

    private Connection con;

    // Construtor - conecta ao banco
    public UsuarioDAO() {
        this.con = ConnectionFactory.getConnection();
    }

    // Método para cadastrar um novo usuário no banco
    public void cadastrar(Usuario usuario) {

        String sql = "INSERT INTO usuarios (nome, email, senha, dataCadastro) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, usuario.getDataCadastro());

            stmt.execute();
            System.out.println("Usuário cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar usuário: " + e.getMessage());
        }
    }

    // Método para buscar um usuário pelo email
    // Usado no login para verificar se o usuário existe
    public Usuario buscarPorEmail(String email) {

        String sql = "SELECT * FROM usuarios WHERE email = ?";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            // Se encontrou um usuário com esse email
            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setDataCadastro(rs.getString("dataCadastro"));
                return usuario;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar usuário: " + e.getMessage());
        }

        // Retorna null se não encontrou nenhum usuário com esse email
        return null;
    }

    // Método para atualizar a senha do usuário no banco
    public void atualizarSenha(int idUsuario, String novaSenha) {

        String sql = "UPDATE usuarios SET senha = ? WHERE id = ?";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, novaSenha);
            stmt.setInt(2, idUsuario);

            stmt.execute();
            System.out.println("Senha atualizada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar senha: " + e.getMessage());
        }
    }

    // Método para salvar uma senha no histórico
    // Usado para impedir que o usuário repita senhas antigas
    public void salvarHistoricoSenha(int idUsuario, String senha) {

        String sql = "INSERT INTO historico_senhas (idUsuario, senha, dataAlteracao) VALUES (?, ?, NOW())";
        //"NOW()" é uma função do MySQL que pega a data e hora atual automaticamente.

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, idUsuario);
            stmt.setString(2, senha);

            stmt.execute();
            System.out.println("Senha salva no histórico!");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar histórico: " + e.getMessage());
        }
    }

    // Método para buscar as últimas 3 senhas do usuário
    // Usado para verificar se a nova senha é diferente das anteriores
    public ArrayList<String> buscarUltimasSenhas(int idUsuario) {

        String sql = "SELECT senha FROM historico_senhas WHERE idUsuario = ? ORDER BY dataAlteracao DESC LIMIT 3";
        // "ORDER BY dataAlteracao DESC" ordena do mais recente para o mais antigo.
        // "LIMIT 3" pega só os 3 primeiros.
        ArrayList<String> senhas = new ArrayList<>();

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, idUsuario);

            ResultSet rs = stmt.executeQuery();

            // Adiciona cada senha encontrada na lista
            while (rs.next()) {
                senhas.add(rs.getString("senha"));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar histórico de senhas: " + e.getMessage());
        }

        return senhas;
    }
}