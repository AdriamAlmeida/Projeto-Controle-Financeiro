package com.example.model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DespesaDAO {

    private Connection con;

    // Construtor - conecta ao banco de dados
    public DespesaDAO() {
        this.con = ConnectionFactory.getConnection();
    }

    // Método para cadastrar uma despesa no banco
    public void cadastrar(String descricao, double valor, String dataRegistro, String periodicidade, int idUsuario) {

        // SQL que será executado no banco
        String sql = "INSERT INTO despesas (tipo, descricao, valor, dataRegistro, periodicidade, idUsuario) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            // Prepara o comando SQL
            PreparedStatement stmt = con.prepareStatement(sql);

            // Preenche cada ? do SQL com o valor correto
            stmt.setString(1, "Despesa"); // tipo
            stmt.setString(2, descricao); // descricao
            stmt.setDouble(3, valor); // valor
            stmt.setString(4, dataRegistro); // data
            stmt.setString(5, periodicidade); // periodicidade
            stmt.setInt(6, idUsuario); // id do usuario dono da despesa

            // Executa o comando no banco
            stmt.execute();
            System.out.println("Despesa cadastrada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar despesa: " + e.getMessage());
        }
    }

    // Método para listar todas as despesas de um usuário
    public ArrayList<String> listarPorUsuario(int idUsuario) {

        // SQL que busca todas as despesas do usuario
        String sql = "SELECT * FROM despesas WHERE idUsuario = ?";

        // Lista que vai guardar as despesas encontradas
        ArrayList<String> despesas = new ArrayList<>();

        try {
            // Prepara e executa o comando SQL
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, idUsuario);
            ResultSet resultSet = stmt.executeQuery();

            // Percorre cada linha retornada pelo banco
            while (resultSet.next()) {

                // Monta uma string com os dados da despesa
                String despesa = "\nID: " + resultSet.getInt("id") +
                        "\nDescrição: " + resultSet.getString("descricao") +
                        "\nValor: R$ " + resultSet.getDouble("valor") +
                        "\nData: " + resultSet.getString("dataRegistro") +
                        "\nPeriodicidade: " + resultSet.getString("periodicidade");

                // Adiciona a despesa na lista
                despesas.add(despesa);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar despesas: " + e.getMessage());
        }

        // Retorna a lista com todas as despesas encontradas
        return despesas;
    }

    // Método para somar o total de despesas de um usuário
    public double somarDespesas(int idUsuario) {

        String sql = "SELECT SUM(valor) FROM despesas WHERE idUsuario = ?";
        double total = 0;

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, idUsuario);
            ResultSet resultSet = stmt.executeQuery();

            if (resultSet.next()) {
                total = resultSet.getDouble(1);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao somar despesas: " + e.getMessage());
        }

        return total;
    }
}