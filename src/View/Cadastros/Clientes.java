package View.Cadastros;

import Controller.ClienteDAO;
import DAO.FabricaConexao;
import Model.ModelClientes;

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

public class Clientes extends JFrame {
    private JPanel painelPrincipalC;
    private JPanel painelTopo;
    private JPanel painelInf;
    private JButton novoButton;
    private JButton editarButton;
    private JButton deletarButton;
    private JButton salvarButton;
    private JButton sairButton;
    private JTextField jtextNome;
    private JTextField jtextCPF;
    private JTextField jtextTelefone;
    private JTextField jtextEmail;
    private JTextField jtextEndereco;
    private JTextField jtextDataNasc;
    private JTable tabelaClientes;
    private JPanel painelTabela;
    private JTextField jtextId;

    public Clientes() {
        setSize(900,600);
        setContentPane(painelPrincipalC);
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
                jtextNome.requestFocus();
                jtextCPF.requestFocus();
                jtextDataNasc.requestFocus();
                jtextEmail.requestFocus();
                jtextTelefone.requestFocus();
                jtextEndereco.requestFocus();
            }
        });

        editarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarCliente();
                carregarDados();
                limpaCampo();
            }
        });

        deletarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deletarCliente();
                limpaCampo();
                carregarDados();
                desabilita();
                novoButton.setEnabled(true);
            }
        });

        salvarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String nome = jtextNome.getText().toString().trim();
                String cpf = jtextCPF.getText().toString().trim();
                String dataNasc = jtextDataNasc.getText().toString().trim();
                String email = jtextEmail.getText().toString().trim();
                String telefone = jtextTelefone.getText().toString().trim();
                String endereco = jtextEndereco.getText().toString().trim();
                ModelClientes mdc = new ModelClientes();
                mdc.setNomeCliente(nome);
                mdc.setCpfCliente(cpf);
                mdc.setDataNascCliente(dataNasc);
                mdc.setTelCliente(telefone);
                mdc.setEmailCliente(email);
                mdc.setEndCliente(endereco);

                ClienteDAO dao = new ClienteDAO();
                dao.InserirCliente(mdc);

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

        tabelaClientes.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                habilita();

                if (!e.getValueIsAdjusting()) {
                    int linhaSelecionada = tabelaClientes.getSelectedRow();

                    if (linhaSelecionada != -1) {
                        //Preencher os campos de texto com os dados da linha selecioanda
                        jtextId.setText(tabelaClientes.getValueAt(linhaSelecionada, 0).toString());
                        jtextNome.setText(tabelaClientes.getValueAt(linhaSelecionada, 1).toString());
                        jtextCPF.setText(tabelaClientes.getValueAt(linhaSelecionada, 2).toString());
                        jtextDataNasc.setText(tabelaClientes.getValueAt(linhaSelecionada, 3).toString());
                        jtextEmail.setText(tabelaClientes.getValueAt(linhaSelecionada, 4).toString());
                        jtextTelefone.setText(tabelaClientes.getValueAt(linhaSelecionada, 5).toString());
                        jtextEndereco.setText(tabelaClientes.getValueAt(linhaSelecionada, 6).toString());
                    }
                }
            }
        });

        jtextNome.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextNome.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextNome.setBackground(new Color(220,220,220));
            }
        });

        jtextCPF.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextCPF.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextCPF.setBackground(new Color(220,220,220));
            }
        });

        jtextDataNasc.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextDataNasc.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextDataNasc.setBackground(new Color(220,220,220));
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

        jtextTelefone.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextTelefone.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextTelefone.setBackground(new Color(220,220,220));
            }
        });

        jtextEndereco.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextEndereco.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextEndereco.setBackground(new Color(220,220,220));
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

    //Carregar os dados do banco de dados para a tabela de cadastro clientes//
    public void carregarDados() {
        //Conectar ao banco de dados e obter os dados
        try (Connection conn = FabricaConexao.conectar()){
            String query = "SELECT id_cliente,nome_cliente,cpf_cliente,dataNasc_cliente," +
                    "email_cliente,tel_cliente,end_cliente FROM clientes";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            //Obter as colunas da tabela
            Vector <String> colunas = new Vector<>();
            colunas.add("ID");
            colunas.add("Nome");
            colunas.add("CPF");
            colunas.add("Data Nasc.");
            colunas.add("Email");
            colunas.add("Telefone");
            colunas.add("Endereço");

            //Obter os dados da tabela
            Vector<Vector<Object>> dados = new Vector<>();
            while (rs.next()) {
                Vector <Object> linha = new Vector<>();
                linha.add(rs.getString("id_cliente"));
                linha.add(rs.getString("nome_cliente"));
                linha.add(rs.getString("cpf_cliente"));
                linha.add(rs.getString("dataNasc_cliente"));
                linha.add(rs.getString("email_cliente"));
                linha.add(rs.getString("tel_cliente"));
                linha.add(rs.getString("end_cliente"));
                dados.add(linha);
            }

            tabelaClientes.setModel(new DefaultTableModel(dados,colunas));
            tabelaClientes.setRowHeight(20);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados","Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Editar cadastro já existente
    public void editarCliente() {
        int id;
        String nome, cpf, dataNasc, email, telefone, endereco;

        id = Integer.parseInt(jtextId.getText());
        nome = jtextNome.getText();
        cpf = jtextCPF.getText();
        dataNasc = jtextDataNasc.getText();
        email = jtextEmail.getText();
        telefone = jtextTelefone.getText();
        endereco = jtextEndereco.getText();

        ModelClientes c = new ModelClientes();
        c.setIdCliente(id);
        c.setNomeCliente(nome);
        c.setCpfCliente(cpf);
        c.setDataNascCliente(dataNasc);
        c.setEmailCliente(email);
        c.setTelCliente(telefone);
        c.setEndCliente(endereco);

        ClienteDAO dao = new ClienteDAO();
        dao.EditarCliente(c);
    }

    //Deleta os dados do banco de dados e da Jtable quando solicitado//
    public void deletarCliente() {
        int id;

        int conf = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);

        if (conf == JOptionPane.YES_OPTION) {
            id = Integer.parseInt(jtextId.getText()); // Pega o id e converte pra string

            ModelClientes c = new ModelClientes();
            c.setIdCliente(id);

            ClienteDAO dao = new ClienteDAO();
            dao.DeletarCliente(c);

            JOptionPane.showMessageDialog(null,"Cliente deletado com sucesso!");
        }
    }

    //Desabilita os campos para edição//
    public void desabilita() {
        jtextNome.setEnabled(false);
        jtextCPF.setEnabled(false);
        jtextDataNasc.setEnabled(false);
        jtextEmail.setEnabled(false);
        jtextTelefone.setEnabled(false);
        jtextEndereco.setEnabled(false);
    }

    //Habilita os campos para edição//
    public void habilita() {
        jtextNome.setEnabled(true);
        jtextCPF.setEnabled(true);
        jtextDataNasc.setEnabled(true);
        jtextEmail.setEnabled(true);
        jtextTelefone.setEnabled(true);
        jtextEndereco.setEnabled(true);
    }

    //Limpa os campos//
    public void limpaCampo() {
        jtextNome.setText("");
        jtextCPF.setText("");
        jtextDataNasc.setText("");
        jtextEmail.setText("");
        jtextTelefone.setText("");
        jtextEndereco.setText("");
    }
}

