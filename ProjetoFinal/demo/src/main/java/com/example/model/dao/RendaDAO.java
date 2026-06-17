package com.example.model.dao;

import com.example.model.Renda;
import com.example.model.renda.SalarioFixo;
import com.example.model.renda.Bonus;
import com.example.model.renda.Desconto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RendaDAO {

    private Connection con;

    // Construtor - conecta ao banco
    public RendaDAO() {
        this.con = ConnectionFactory.getConnection();
    }

    // Método para cadastrar um Salário Fixo no banco
    public void cadastrarSalarioFixo(SalarioFixo salario, int idUsuario) {

        String sql = "INSERT INTO rendas (tipo, descricao, valor, data, idUsuario, mesReferencia, anoReferencia, motivo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, "SalarioFixo");
            stmt.setString(2, salario.getDescricao());
            stmt.setDouble(3, salario.getValor());
            stmt.setString(4, salario.getData());
            stmt.setInt(5, idUsuario);
            stmt.setInt(6, salario.getMesReferencia());
            stmt.setInt(7, salario.getAnoReferencia());
            stmt.setString(8, ""); // salario nao tem motivo

            stmt.execute();
            System.out.println("Salário cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar salário: " + e.getMessage());
        }
    }

    // Método para cadastrar um Bônus no banco
    public void cadastrarBonus(Bonus bonus, int idUsuario) {

        String sql = "INSERT INTO rendas (tipo, descricao, valor, data, idUsuario, mesReferencia, anoReferencia, motivo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, "Bonus");
            stmt.setString(2, bonus.getDescricao());
            stmt.setDouble(3, bonus.getValor());
            stmt.setString(4, bonus.getData());
            stmt.setInt(5, idUsuario);
            stmt.setInt(6, 0); // bonus nao tem mes referencia
            stmt.setInt(7, 0); // bonus nao tem ano referencia
            stmt.setString(8, bonus.getMotivo());

            stmt.execute();
            System.out.println("Bônus cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar bônus: " + e.getMessage());
        }
    }

    // Método para cadastrar um Desconto no banco
    public void cadastrarDesconto(Desconto desconto, int idUsuario) {

        String sql = "INSERT INTO rendas (tipo, descricao, valor, data, idUsuario, mesReferencia, anoReferencia, motivo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, "Desconto");
            stmt.setString(2, desconto.getDescricao());
            stmt.setDouble(3, desconto.getValor());
            stmt.setString(4, desconto.getData());
            stmt.setInt(5, idUsuario);
            stmt.setInt(6, 0); // desconto nao tem mes referencia
            stmt.setInt(7, 0); // desconto nao tem ano referencia
            stmt.setString(8, desconto.getMotivo());

            stmt.execute();
            System.out.println("Desconto cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar desconto: " + e.getMessage());
        }
    }

    // Método para listar todas as rendas de um usuário
    public ArrayList<Renda> listarPorUsuario(int idUsuario) {

        String sql = "SELECT * FROM rendas WHERE idUsuario = ?";
        ArrayList<Renda> rendas = new ArrayList<>();

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, idUsuario);
            ResultSet resultSet = stmt.executeQuery();

            // Para cada linha retornada pelo banco, cria o objeto certo
            while (resultSet.next()) {

                String tipo = resultSet.getString("tipo");
                Renda renda = null;

                // Verifica qual tipo de renda é e cria o objeto correto
                if (tipo.equals("SalarioFixo")) {
                    SalarioFixo salario = new SalarioFixo();
                    salario.setMesReferencia(resultSet.getInt("mesReferencia"));
                    salario.setAnoReferencia(resultSet.getInt("anoReferencia"));
                    renda = salario;

                } else if (tipo.equals("Bonus")) {
                    Bonus bonus = new Bonus();
                    bonus.setMotivo(resultSet.getString("motivo"));
                    renda = bonus;

                } else if (tipo.equals("Desconto")) {
                    Desconto desconto = new Desconto();
                    desconto.setMotivo(resultSet.getString("motivo"));
                    renda = desconto;
                }

                // Campos comuns a todas as rendas
                if (renda != null) {
                    renda.setIdRenda(resultSet.getInt("id"));
                    renda.setDescricao(resultSet.getString("descricao"));
                    renda.setValor(resultSet.getDouble("valor"));
                    renda.setData(resultSet.getString("data"));
                    rendas.add(renda);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar rendas: " + e.getMessage());
        }

        return rendas;
    }
}