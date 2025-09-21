package Controller;

import DAO.FabricaConexao;
import Model.ModelProdutos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProdutoDAO {

    public ResultSet ListaProdutos() {
        String sql = "SELECT * FROM produtos";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.out.println("Erro ao selecionar produtos: " + e.getMessage());
        }
        return null;
    }

    public void InserirProdutos(ModelProdutos p) {
        String sql = "INSERT INTO produtos (desc_prod, precoCompra_prod, precoVenda_prod, qtdeEstoque_prod) VALUES (?,?,?,?)";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getDescProd());
            stmt.setDouble(2,p.getPrecoCompraProd());
            stmt.setDouble(3,p.getPrecoVendaProd());
            stmt.setInt(4,p.getQtdeEstoqueProd());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inserir produto: " + e.getMessage());
        }
    }

    public void EditarProdutos(ModelProdutos p) {
        String sql = "UPDATE produtos SET desc_prod = ?, precoCompra_prod = ?, precoVenda_prod = ?, qtdeEstoque_prod = ? WHERE id_prod = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getDescProd());
            stmt.setDouble(2,p.getPrecoCompraProd());
            stmt.setDouble(3,p.getPrecoVendaProd());
            stmt.setInt(4,p.getQtdeEstoqueProd());
            stmt.setInt(5,p.getIdProd());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao alterar produto: " + e.getMessage());
        }
    }

    public void DeletarProdutos(ModelProdutos p) {
        String sql = "DELETE FROM produtos WHERE id_prod = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, p.getIdProd());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao deletar produto: " + e.getMessage());
        }
    }
}
