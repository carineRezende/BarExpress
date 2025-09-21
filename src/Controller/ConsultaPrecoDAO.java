package Controller;

import DAO.FabricaConexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultaPrecoDAO {

    public ResultSet FiltroPreco(String id) {
        String sql = "SELECT desc_prod, precoVenda_prod FROM produtos WHERE id_prod = ?";
        try {
            Connection conn = FabricaConexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Integer.parseInt(id));
            return stmt.executeQuery();
        } catch (SQLException e) {
            System.out.println("Erro ao selecionar usuários: " + e.getMessage());
        }
        return null;
    }
}

