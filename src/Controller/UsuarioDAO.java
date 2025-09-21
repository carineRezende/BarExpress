package Controller;

import DAO.FabricaConexao;
import Model.ModelClientes;
import Model.ModelUsuarios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public ResultSet ListaUsuario() {

        String sql = "SELECT * FROM usuarios";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.out.println("Erro ao selecionar usuários: " + e.getMessage());
        }
        return null;
    }

    public void InserirUsuario(ModelUsuarios u) {
        String sql = "INSERT INTO usuarios (nome_usuario,cpf_usuario,dataNasc_usuario," +
                "end_usuario,email_usuario,tel_usuario,dataIni_usuario,login_usuario,senha_usuario,perfil_usuario) VALUES (?, ?, ?,?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, u.getNomeUsuario());
            stmt.setString(2, u.getCpfUsuario());
            stmt.setString(3,u.getDataNascUsuario());
            stmt.setString(4, u.getEndUsuario());
            stmt.setString(5, u.getEmailUsuario());
            stmt.setString(6, u.getTelUsuario());
            stmt.setString(7, u.getDataIni());
            stmt.setString(8, u.getLoginUsuario());
            stmt.setString(9, u.getSenhaUsuario());
            stmt.setString(10, u.getPerfilUsuario());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public void EditarUsuario(ModelUsuarios u) {
        String sql = "UPDATE usuarios SET nome_usuario = ?,cpf_usuario = ?,dataNasc_usuario = ?," +
                "end_usuario = ?,email_usuario = ?,tel_usuario = ?,dataIni_usuario = ?,login_usuario = ?,senha_usuario = ?,perfil_usuario = ? WHERE id_usuario = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, u.getNomeUsuario());
            stmt.setString(2, u.getCpfUsuario());
            stmt.setString(3,u.getDataNascUsuario());
            stmt.setString(4, u.getEndUsuario());
            stmt.setString(5, u.getEmailUsuario());
            stmt.setString(6, u.getTelUsuario());
            stmt.setString(7, u.getDataIni());
            stmt.setString(8, u.getLoginUsuario());
            stmt.setString(9, u.getSenhaUsuario());
            stmt.setString(10, u.getPerfilUsuario());
            stmt.setInt(11, u.getIdUsuario());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao editar: " + e.getMessage());
        }
    }

    public void DeletarUsuario(ModelUsuarios u) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,u.getIdUsuario());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao deletar: " + e.getMessage());
        }

    }

    // A minha tabela usuários também tem os dados dos vendedores junto, então toda vez que cadastra um usuário no BD,
    // ele já vem com as infos pessoais (nome, cpf, etc..). Sendo assim, se o usuario tiver o cadastrado de vendedor, ele vai ser filtrado
    public ResultSet FiltroVendedores() {
        String sql = "SELECT nome_usuario, cpf_usuario FROM usuarios WHERE perfil_usuario = 'Vendedor'";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.out.println("Erro ao selecionar usuários: " + e.getMessage());
        }
        return null;
    }
}
