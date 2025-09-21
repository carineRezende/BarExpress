package Controller;

import DAO.FabricaConexao;
import Model.ModelClientes;
import Model.ModelFornecedores;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FornecedorDAO {

    public ResultSet ListaFornecedores() {

        String sql = "SELECT * FROM fornecedores";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.out.println("Erro ao selecionar clientes: " + e.getMessage());
        }
        return null;
    }

    public void InserirFornecedor(ModelFornecedores f) {
        String sql = "INSERT INTO fornecedores (razSocial_fornecedor, cnpj_fornecedor, email_fornecedor, tel_fornecedor, end_fornecedor) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, f.getRazSocialFornecedor());
            stmt.setString(2, f.getCnpjFornecedor());
            stmt.setString(3, f.getEmailFornecedor());
            stmt.setString(4, f.getTelFornecedor());
            stmt.setString(5, f.getEndFornecedor());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public void EditarFornecedor(ModelFornecedores f) {
        String sql = "UPDATE fornecedores SET razSocial_fornecedor = ?, cnpj_fornecedor = ?, email_fornecedor = ?, tel_fornecedor = ?, end_fornecedor = ? WHERE id_fornecedor = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, f.getRazSocialFornecedor());
            stmt.setString(2, f.getCnpjFornecedor());
            stmt.setString(3, f.getEmailFornecedor());
            stmt.setString(4, f.getTelFornecedor());
            stmt.setString(5, f.getEndFornecedor());
            stmt.setInt(6, f.getIdFornecedor());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao editar: " + e.getMessage());
        }
    }

    public void DeletarFornecedor(ModelFornecedores f) {
        String sql = "DELETE FROM fornecedores WHERE id_fornecedor = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, f.getIdFornecedor());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao deletar: " + e.getMessage());
        }

    }
}
