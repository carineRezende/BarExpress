package Controller;

import DAO.FabricaConexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EstoqueDAO {

    public ResultSet ListaEstoque() {
        String sql = "SELECT * FROM produtos";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.out.println("Erro ao selecionar usuários: " + e.getMessage());
        }
        return null;
    }

    //Adicionar itens ao estoque do produto
    public void AddEstoque(int id, int qtd) {
        String sql = "UPDATE produtos SET qtdeEstoque_prod = qtdeEstoque_prod + ? WHERE id_prod = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,qtd);
            stmt.setInt(2,id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao adicionar estoque: " + e.getMessage());
        }
    }

    //Remover itens ao estoque do produto
    public void RemoveEstoque(int id, int qtd) {
        String sql = "UPDATE produtos SET qtdeEstoque_prod = qtdeEstoque_prod - ? WHERE id_prod = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,qtd);
            stmt.setInt(2,id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao adicionar estoque: " + e.getMessage());
        }
    }
}
