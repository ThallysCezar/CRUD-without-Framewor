package org.example.repository.dao;

import org.example.service.TrufaService;

import java.sql.*;

public class TrufaDAO {

    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String user = "postgres";
    private final String password = "123456";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    //CREATE
    public void adicionar(String sabor, double preco) {
        String sql = "INSERT INTO trufa (sabor, preco) VALUES (?, ?)";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sabor);
            stmt.setDouble(2, preco);
            stmt.executeUpdate();
            System.out.println("Trufa adicionada!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //READ
    public void listar() {
        String sql = "SELECT * FROM trufa";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                System.out.println("ID" + rs.getInt("id") + ", Sabor: " + rs.getString("sabor") + ", Preço: " + rs.getDouble("preco"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //UPDATE
    public void atualizar(int id, String novoSabor, double novoPreco) {
        String sql = "UPDATE trufa SET sabor=?, preco=? WHERE id=?";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, novoSabor);
            stmt.setDouble(2, novoPreco);
            stmt.setInt(3, id);
            int rows = stmt.executeUpdate();
            if (rows > 0){
                System.out.println("Trufa atualizada!");
            } else {
                System.out.println("Trufa não encontrada!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //DELETE
    public void deletar(int id) {
        String sql = "DELETE FROM trufa WHERE id=?";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0){
                System.out.println("Trufa removida!");
            } else {
                System.out.println("Trufa não encontrada!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
