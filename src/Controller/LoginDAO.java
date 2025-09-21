package Controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import DAO.FabricaConexao;
import Model.ModelUsuarios;
import Model.ModelUsuarios;

public class LoginDAO {

    public ModelUsuarios validarLogin(String login_usuario, String senha_usuario, String perfil_usuario) {
        int result = 0;
        ModelUsuarios levaDados;
        levaDados = null;
        String sql = "SELECT * FROM usuarios WHERE login_usuario = ? AND senha_usuario = ? AND perfil_usuario = ?";
        try (Connection conn = FabricaConexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) { //preparedstatement é quem vai fazer a conexão, conn só abre a porta

            stmt.setString(1, login_usuario);
            stmt.setString(2, senha_usuario);
            stmt.setString(3, perfil_usuario);
            ResultSet rs = stmt.executeQuery(); //trouxe a resposta
            while(rs.next()) {
                levaDados = new ModelUsuarios();
                levaDados.setLoginUsuario(rs.getNString("login_usuario"));
                levaDados.setSenhaUsuario(rs.getNString("senha_usuario"));
                levaDados.setPerfilUsuario(rs.getNString("perfil_usuario"));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao validar login: " + e.getMessage());
        }
        return levaDados;
    }
}
// static quem é dono é a classe