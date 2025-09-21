package View.Cadastros;

import Controller.ClienteDAO;
import Controller.FornecedorDAO;
import DAO.FabricaConexao;
import Model.ModelClientes;
import Model.ModelFornecedores;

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

public class Fornecedores extends JFrame{
    private JPanel painelPrincipalF;
    private JPanel painelTopo;
    private JPanel painelInf;
    private JPanel painelTabela;
    private JTextField jtextId;
    private JTextField jtextRazSocial;
    private JTextField jtextCNPJ;
    private JTextField jtextEmail;
    private JTextField jtextTel;
    private JTextField jtextEnd;
    private JButton novoButton;
    private JButton editarButton;
    private JButton deletarButton;
    private JButton salvarButton;
    private JButton sairButton;
    private JTable tabelaFornecedores;

    public Fornecedores() {

        setTitle("Fornecedores");
        setSize(900,600);
        setContentPane(painelPrincipalF);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        carregarDados();
        desabilita();
        jtextId.setEnabled(false);

        novoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                habilita();
                jtextRazSocial.requestFocus();
                jtextCNPJ.requestFocus();
                jtextEmail.requestFocus();
                jtextTel.requestFocus();
                jtextEnd.requestFocus();
            }
        });

        editarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarFornecedor();
                carregarDados();
                limpaCampo();
            }
        });

        deletarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deletarFornecedor();
                limpaCampo();
                carregarDados();
                desabilita();
                novoButton.setEnabled(true);
            }
        });

        salvarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String razaoSocial = jtextRazSocial.getText().toString().trim();
                String cnpj = jtextCNPJ.getText().toString().trim();
                String email = jtextEmail.getText().toString().trim();
                String telefone = jtextTel.getText().toString().trim();
                String endereco = jtextEnd.getText().toString().trim();

                ModelFornecedores mdc = new ModelFornecedores();
                mdc.setRazSocialFornecedor(razaoSocial);
                mdc.setCnpjFornecedor(cnpj);
                mdc.setEmailFornecedor(email);
                mdc.setTelFornecedor(telefone);
                mdc.setEndFornecedor(endereco);

                FornecedorDAO dao = new FornecedorDAO();
                dao.InserirFornecedor(mdc);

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

        tabelaFornecedores.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                habilita();

                if (!e.getValueIsAdjusting()) {
                    int linhaSelecionada = tabelaFornecedores.getSelectedRow();

                    if (linhaSelecionada != -1) {
                        //Preencher os campos de texto com os dados da linha selecioanda
                        jtextId.setText(tabelaFornecedores.getValueAt(linhaSelecionada, 0).toString());
                        jtextRazSocial.setText(tabelaFornecedores.getValueAt(linhaSelecionada, 1).toString());
                        jtextCNPJ.setText(tabelaFornecedores.getValueAt(linhaSelecionada, 2).toString());
                        jtextEmail.setText(tabelaFornecedores.getValueAt(linhaSelecionada, 3).toString());
                        jtextTel.setText(tabelaFornecedores.getValueAt(linhaSelecionada, 4).toString());
                        jtextEnd.setText(tabelaFornecedores.getValueAt(linhaSelecionada, 5).toString());
                    }
                }
            }
        });

        jtextRazSocial.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextRazSocial.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextRazSocial.setBackground(new Color(220,220,220));
            }
        });

        jtextCNPJ.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextCNPJ.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextCNPJ.setBackground(new Color(220,220,220));
            }
        });

        jtextEmail.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextEmail.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextEmail.setBackground(new Color(220,220,220));
            }
        });

        jtextTel.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextTel.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextTel.setBackground(new Color(220,220,220));
            }
        });

        jtextEnd.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextEnd.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextEnd.setBackground(new Color(220,220,220));
            }
        });

        jtextId.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextId.setBackground(new Color(220,220,220));
            }
        });
    }

    //Carregar os dados do banco de dados para a tabela de cadastro fornecedores//
    public void carregarDados() {
        //Conectar ao banco de dados e obter os dados
        try (Connection conn = FabricaConexao.conectar()){
            String query = "SELECT id_fornecedor,razSocial_fornecedor, cnpj_fornecedor, email_fornecedor, " +
                    "tel_fornecedor, end_fornecedor FROM fornecedores";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            //Obter as colunas da tabela
            Vector<String> colunas = new Vector<>();
            colunas.add("ID");
            colunas.add("Razão Social");
            colunas.add("CNPJ");
            colunas.add("Email");
            colunas.add("Telefone");
            colunas.add("Endereço");

            //Obter os dados da tabela
            Vector<Vector<Object>> dados = new Vector<>();
            while (rs.next()) {
                Vector <Object> linha = new Vector<>();
                linha.add(rs.getString("id_fornecedor"));
                linha.add(rs.getString("razSocial_fornecedor"));
                linha.add(rs.getString("cnpj_fornecedor"));
                linha.add(rs.getString("email_fornecedor"));
                linha.add(rs.getString("tel_fornecedor"));
                linha.add(rs.getString("end_fornecedor"));
                dados.add(linha);
            }

            tabelaFornecedores.setModel(new DefaultTableModel(dados,colunas));
            tabelaFornecedores.setRowHeight(20);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados","Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Editar cadastro já existente
    public void editarFornecedor() {
        int id;
        String razaoSocial, cnpj, email, telefone, endereco;

        id = Integer.parseInt(jtextId.getText());
        razaoSocial = jtextRazSocial.getText();
        cnpj = jtextCNPJ.getText();
        email = jtextEmail.getText();
        telefone = jtextTel.getText();
        endereco = jtextEnd.getText();

        ModelFornecedores f = new ModelFornecedores();
        f.setIdFornecedor(id);
        f.setRazSocialFornecedor(razaoSocial);
        f.setCnpjFornecedor(cnpj);
        f.setEmailFornecedor(email);
        f.setTelFornecedor(telefone);
        f.setEndFornecedor(endereco);

        FornecedorDAO dao = new FornecedorDAO();
        dao.EditarFornecedor(f);
    }

    //Deleta os dados do banco de dados e da Jtable quando solicitado//
    public void deletarFornecedor() {
        int id;

        int conf = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);

        if (conf == JOptionPane.YES_OPTION) {
            id = Integer.parseInt(jtextId.getText()); // Pega o id e converte pra string

            ModelFornecedores f = new ModelFornecedores();
            f.setIdFornecedor(id);

            FornecedorDAO dao = new FornecedorDAO();
            dao.DeletarFornecedor(f);

            JOptionPane.showMessageDialog(null,"Cliente deletado com sucesso!");
        }
    }

    //Desabilita os campos para edição//
    public void desabilita() {
        jtextRazSocial.setEnabled(false);
        jtextCNPJ.setEnabled(false);
        jtextEmail.setEnabled(false);
        jtextTel.setEnabled(false);
        jtextEnd.setEnabled(false);
    }

    //Habilita os campos para edição//
    public void habilita() {
        jtextRazSocial.setEnabled(true);
        jtextCNPJ.setEnabled(true);
        jtextEmail.setEnabled(true);
        jtextTel.setEnabled(true);
        jtextEnd.setEnabled(true);
    }

    //Limpa os campos//
    public void limpaCampo() {
        jtextRazSocial.setText("");
        jtextCNPJ.setText("");
        jtextEmail.setText("");
        jtextTel.setText("");
        jtextEnd.setText("");
    }
}
