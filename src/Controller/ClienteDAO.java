package Controller;

import DAO.FabricaConexao;
import Model.ModelClientes;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO {

    public ResultSet ListaClientes() {

        String sql = "SELECT * FROM clientes";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.out.println("Erro ao selecionar clientes: " + e.getMessage());
        }
        return null;
    }

    public void InserirCliente(ModelClientes c) {
        String sql = "INSERT INTO clientes (nome_cliente, cpf_cliente, dataNasc_cliente, email_cliente, tel_cliente, end_cliente) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, c.getNomeCliente());
            stmt.setString(2, c.getCpfCliente());
            stmt.setString(3, c.getDataNascCliente());
            stmt.setString(4, c.getEmailCliente());
            stmt.setString(5, c.getTelCliente());
            stmt.setString(6, c.getEndCliente());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public void EditarCliente(ModelClientes c) {
        String sql = "UPDATE clientes SET nome_cliente = ?, cpf_cliente = ?, dataNasc_cliente = ?, email_cliente = ?, tel_cliente = ?, end_cliente = ? WHERE id_cliente = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, c.getNomeCliente());
            stmt.setString(2, c.getCpfCliente());
            stmt.setString(3, c.getDataNascCliente());
            stmt.setString(4, c.getEmailCliente());
            stmt.setString(5, c.getTelCliente());
            stmt.setString(6, c.getEndCliente());
            stmt.setInt(7, c.getIdCliente());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao editar: " + e.getMessage());
        }
    }

    public void DeletarCliente(ModelClientes c) {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,c.getIdCliente());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao deletar: " + e.getMessage());
        }

    }
}


