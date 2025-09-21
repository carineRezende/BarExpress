package View.Cadastros;

import Controller.ProdutoDAO;
import DAO.FabricaConexao;
import Model.ModelProdutos;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

public class Produtos extends JFrame{
    private JPanel painelPrincipalP;
    private JPanel painelTopo;
    private JPanel painelInf;
    private JPanel painelTabela;
    private JTextField jtextNomeProd;
    private JTextField jtextPrecoCompra;
    private JTextField jtextPrecoVenda;
    private JTextField jtextQtde;
    private JButton novoButton;
    private JButton editarButton;
    private JButton salvarButton;
    private JButton sairButton;
    private JButton deletarButton;
    private JTable tabelaProdutos;
    private JTextField jtextIdProd;

    public Produtos() {

        setTitle("Produtos");
        setSize(800,500);
        setContentPane(painelPrincipalP);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        carregarDados();
        desabilita();
        jtextIdProd.setEnabled(false);

        novoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                habilita();
                jtextNomeProd.requestFocus();
                jtextPrecoCompra.requestFocus();
                jtextPrecoVenda.requestFocus();
                jtextQtde.requestFocus();
            }
        });

        editarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarProduto();
                carregarDados();
                limpaCampo();
            }
        });

        deletarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deletarProduto();
                limpaCampo();
                carregarDados();
                desabilita();
                novoButton.setEnabled(true);
            }
        });

        salvarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String desc_prod = jtextNomeProd.getText().toString().trim();
                double precoCompra = Double.parseDouble(jtextPrecoCompra.getText().toString().trim());
                double precoVenda = Double.parseDouble(jtextPrecoVenda.getText().toString().trim());
                int qtde = Integer.parseInt(jtextQtde.getText().toString().trim());

                ModelProdutos mdc = new ModelProdutos();
                mdc.setDescProd(desc_prod);
                mdc.setPrecoCompraProd(precoCompra);
                mdc.setPrecoVendaProd(precoVenda);
                mdc.setQtdeEstoqueProd(qtde);

                ProdutoDAO dao = new ProdutoDAO();
                dao.InserirProdutos(mdc);

                carregarDados();
                limpaCampo();
                desabilita();
            }
        });

        sairButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        tabelaProdutos.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                habilita();

                if (!e.getValueIsAdjusting()) {
                    int linhaSelecionada = tabelaProdutos.getSelectedRow();

                    if (linhaSelecionada != -1) {
                        //Preencher os campos de texto com os dados da linha selecioanda
                        jtextIdProd.setText(tabelaProdutos.getValueAt(linhaSelecionada, 0).toString());
                        jtextNomeProd.setText(tabelaProdutos.getValueAt(linhaSelecionada, 1).toString());
                        jtextPrecoCompra.setText(tabelaProdutos.getValueAt(linhaSelecionada, 2).toString());
                        jtextPrecoVenda.setText(tabelaProdutos.getValueAt(linhaSelecionada, 3).toString());
                        jtextQtde.setText(tabelaProdutos.getValueAt(linhaSelecionada, 4).toString());
                    }
                }
            }
        });

        jtextNomeProd.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextNomeProd.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextNomeProd.setBackground(new Color(220,220,220));
            }
        });

        jtextPrecoCompra.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextPrecoCompra.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextPrecoCompra.setBackground(new Color(220,220,220));
            }
        });

        jtextPrecoVenda.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextPrecoVenda.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextPrecoVenda.setBackground(new Color(220,220,220));
            }
        });

        jtextQtde.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextQtde.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextQtde.setBackground(new Color(220,220,220));
            }
        });

        jtextIdProd.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextIdProd.setBackground(new Color(220,220,220));
            }
        });
    }

    //Carregar os dados do banco de dados para a tabela de cadastro clientes//
    public void carregarDados() {
        //Conectar ao banco de dados e obter os dados
        try (Connection conn = FabricaConexao.conectar()){
            String query = "SELECT id_prod, desc_prod, precoCompra_prod, precoVenda_prod, qtdeEstoque_prod FROM produtos";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            //Obter as colunas da tabela
            Vector<String> colunas = new Vector<>();
            colunas.add("ID");
            colunas.add("Descrição Produto");
            colunas.add("Preço Compra");
            colunas.add("Preço Venda");
            colunas.add("Quantidade");

            //Obter os dados da tabela
            Vector<Vector<Object>> dados = new Vector<>();
            while (rs.next()) {
                Vector <Object> linha = new Vector<>();
                linha.add(rs.getString("id_prod"));
                linha.add(rs.getString("desc_prod"));
                linha.add(rs.getString("precoCompra_prod"));
                linha.add(rs.getString("precoVenda_prod"));
                linha.add(rs.getString("qtdeEstoque_prod"));
                dados.add(linha);
            }

            tabelaProdutos.setModel(new DefaultTableModel(dados,colunas));
            tabelaProdutos.setRowHeight(20);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados","Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Editar cadastro já existente
    public void editarProduto() {
        int id, qtde;
        String desc;
        double precoCompra, precoVenda;

        id = Integer.parseInt(jtextIdProd.getText());
        desc = jtextNomeProd.getText();
        precoCompra = Double.parseDouble(jtextPrecoCompra.getText());
        precoVenda = Double.parseDouble(jtextPrecoVenda.getText());
        qtde = Integer.parseInt(jtextQtde.getText());

        ModelProdutos p = new ModelProdutos();
        p.setIdProd(id);
        p.setDescProd(desc);
        p.setPrecoCompraProd(precoCompra);
        p.setPrecoVendaProd(precoVenda);
        p.setQtdeEstoqueProd(qtde);

        ProdutoDAO dao = new ProdutoDAO();
        dao.EditarProdutos(p);
    }

    //Deleta os dados do banco de dados e da Jtable quando solicitado//
    public void deletarProduto() {
        int id;

        int conf = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);

        if (conf == JOptionPane.YES_OPTION) {
            id = Integer.parseInt(jtextIdProd.getText()); // Pega o id e converte pra string

            ModelProdutos p = new ModelProdutos();
            p.setIdProd(id);

            ProdutoDAO dao = new ProdutoDAO();
            dao.DeletarProdutos(p);

            JOptionPane.showMessageDialog(null,"Produto deletado com sucesso!");
        }
    }

    //Desabilita os campos para edição//
    public void desabilita() {
        jtextNomeProd.setEnabled(false);
        jtextPrecoCompra.setEnabled(false);
        jtextPrecoVenda.setEnabled(false);
        jtextQtde.setEnabled(false);
    }

    //Habilita os campos para edição//
    public void habilita() {
        jtextNomeProd.setEnabled(true);
        jtextPrecoCompra.setEnabled(true);
        jtextPrecoVenda.setEnabled(true);
        jtextQtde.setEnabled(true);
    }

    //Limpa os campos//
    public void limpaCampo() {
        jtextNomeProd.setText("");
        jtextPrecoCompra.setText("");
        jtextPrecoVenda.setText("");
        jtextQtde.setText("");
    }
}
