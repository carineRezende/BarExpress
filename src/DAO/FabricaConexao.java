package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FabricaConexao {

        private static final String URL = "jdbc:mysql://localhost:3306/barexpress"; // static final = não vai mudar - jdbc é um driverB
        private static final String USUARIO = "root";
        private static final String SENHA = "root";

        public static Connection conectar() { //connection é classe especializada em fazer input e output no java, não funciona sem try/catch
            try {
                Class.forName("com.mysql.cj.jdbc.Driver"); //assinatura do drive que escolhemos
                return DriverManager.getConnection(URL,USUARIO,SENHA); //retorna os objetivos
            } catch (ClassNotFoundException e) {
                System.out.println("Driver JDBC não encontrado: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Erro ao conectar: " + e.getMessage());
            }
            return null; //assim que retornar ele, ele retorna nulo de novo
        }

        public static void desconectar(Connection conn) {
            if (conn != null) { // se for diferente de nulo, é porque conectou com o banco
                try {
                    conn.close();
                    System.out.println("Conexão encerrada."); //se tiver conectado, vai desconectar
                } catch (SQLException e) {
                    System.out.println("Erro ao fechar conexão: " + e.getMessage()); //Se tiver null, não tem o que desconectar
                }
            }
        }
    }

