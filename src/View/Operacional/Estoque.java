package View.Operacional;

import DAO.FabricaConexao;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

public class Estoque extends JFrame{

    private JPanel painelEstoque;
    private JPanel painelTopo;
    private JTable tabelaEstoque;
    private JTextField jtxtfAddEtq;
    private JTextField jtxtRemEtq;
    private JButton addButton;
    private JButton sairButton;
    private JButton removerButton;
    private JTextField jtxtfProd;
    private JPanel painelInf;

    public Estoque() {
        setTitle("Estoque");
        setSize(500,500);
        setContentPane(painelEstoque);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        jtxtfProd.setEnabled(false);
        carregarDados();

        tabelaEstoque.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {

                if (!e.getValueIsAdjusting()) {
                    int linhaSelecionada = tabelaEstoque.getSelectedRow();

                    if (linhaSelecionada != -1) {
                        jtxtfProd.setText(tabelaEstoque.getValueAt(linhaSelecionada, 1).toString());
                    }
                }
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });

        removerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });

        sairButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {dispose();}
        });
    }

    public void carregarDados() {
        //Conectar ao banco de dados e obter os dados
        try (Connection conn = FabricaConexao.conectar()){
            String query = "SELECT id_prod, desc_prod, qtdeEstoque_prod FROM produtos";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            //Obter as colunas da tabela
            Vector<String> colunas = new Vector<>();
            colunas.add("ID");
            colunas.add("Nome");
            colunas.add("Qtd Estoque");

            //Obter os dados da tabela
            Vector<Vector<Object>> dados = new Vector<>();
            while (rs.next()) {
                Vector <Object> linha = new Vector<>();
                linha.add(rs.getString("id_prod"));
                linha.add(rs.getString("desc_prod"));
                linha.add(rs.getInt("qtdeEstoque_prod"));

                dados.add(linha);
            }

            tabelaEstoque.setModel(new DefaultTableModel(dados,colunas));
            tabelaEstoque.setRowHeight(20);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados","Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Não sei como fazer o método de add e remover aqui.

}
