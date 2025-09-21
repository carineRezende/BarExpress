package View.Cadastros;

import Controller.ClienteDAO;
import Controller.UsuarioDAO;
import DAO.FabricaConexao;
import Model.ModelClientes;
import Model.ModelUsuarios;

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

public class Usuarios extends JFrame {

    private JPanel painelPrincipalU;
    private JTable tabelaUsuario;
    private JPanel painelTabela;
    private JPanel painelTopo;
    private JPanel painelInf;
    private JButton novoButton;
    private JButton sairButton;
    private JButton editarButton;
    private JButton deletarButton;
    private JButton salvarButton;
    private JTextField jtextLoginUser;
    private JTextField jtextIdUser;
    private JTextField jtextfEnd;
    private JTextField jtextfEmail;
    private JTextField jtextfDataNasc;
    private JTextField jtextfCpf;
    private JTextField jtextfNome;
    private JTextField jtextfDataIni;
    private JTextField jtextfTel;
    private JTextField jtextfSenha;
    private JComboBox jcbPerfil;

    public Usuarios() {
        setSize(900,600);
        setContentPane(painelPrincipalU);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        carregarDados();
        desabilita();
        jtextIdUser.setEnabled(false);

        novoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                habilita();
                jtextfNome.requestFocus();
                jtextfCpf.requestFocus();
                jtextfDataNasc.requestFocus();
                jtextfEmail.requestFocus();
                jtextfTel.requestFocus();
                jtextfEnd.requestFocus();
                jtextfDataIni.requestFocus();
                jtextLoginUser.requestFocus();
                jtextfSenha.requestFocus();
                jcbPerfil.requestFocus();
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

                String nome = jtextfNome.getText().toString().trim();
                String cpf = jtextfCpf.getText().toString().trim();
                String dataNasc = jtextfDataNasc.getText().toString().trim();
                String email = jtextfEmail.getText().toString().trim();
                String telefone = jtextfTel.getText().toString().trim();
                String endereco = jtextfEnd.getText().toString().trim();
                String dataIni = jtextfDataIni.getText().toString().trim();
                String login = jtextLoginUser.getText().toString().trim();
                String senha = jtextfSenha.getText().toString().trim();
                String perfil = jcbPerfil.getSelectedItem().toString().trim();

                ModelUsuarios mdc = new ModelUsuarios();
                mdc.setNomeUsuario(nome);
                mdc.setCpfUsuario(cpf);
                mdc.setDataNascUsuario(dataNasc);
                mdc.setTelUsuario(telefone);
                mdc.setEmailUsuario(email);
                mdc.setEndUsuario(endereco);
                mdc.setDataIni(dataIni);
                mdc.setLoginUsuario(login);
                mdc.setSenhaUsuario(senha);
                mdc.setPerfilUsuario(perfil);

                UsuarioDAO dao = new UsuarioDAO();
                dao.InserirUsuario(mdc);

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

        tabelaUsuario.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                habilita();

                if (!e.getValueIsAdjusting()) {
                    int linhaSelecionada = tabelaUsuario.getSelectedRow();

                    if (linhaSelecionada != -1) {
                        //Preencher os campos de texto com os dados da linha selecioanda
                        jtextIdUser.setText(tabelaUsuario.getValueAt(linhaSelecionada, 0).toString());
                        jtextfNome.setText(tabelaUsuario.getValueAt(linhaSelecionada, 1).toString());
                        jtextfCpf.setText(tabelaUsuario.getValueAt(linhaSelecionada, 2).toString());
                        jtextfDataNasc.setText(tabelaUsuario.getValueAt(linhaSelecionada, 3).toString());
                        jtextfEnd.setText(tabelaUsuario.getValueAt(linhaSelecionada, 4).toString());
                        jtextfEmail.setText(tabelaUsuario.getValueAt(linhaSelecionada, 5).toString());
                        jtextfTel.setText(tabelaUsuario.getValueAt(linhaSelecionada, 6).toString());
                        jtextfDataIni.setText(tabelaUsuario.getValueAt(linhaSelecionada, 7).toString());
                        jtextLoginUser.setText(tabelaUsuario.getValueAt(linhaSelecionada, 8).toString());
                        jcbPerfil.setSelectedItem(tabelaUsuario.getValueAt(linhaSelecionada, 9).toString());
                    }
                }
            }
        });

        jtextfNome.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfNome.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfNome.setBackground(new Color(220,220,220));
            }
        });

        jtextfCpf.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfCpf.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfCpf.setBackground(new Color(220,220,220));
            }
        });

        jtextfDataNasc.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfDataNasc.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfDataNasc.setBackground(new Color(220,220,220));
            }
        });

        jtextfEmail.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfEmail.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfEmail.setBackground(new Color(220,220,220));
            }
        });

        jtextfTel.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfTel.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfTel.setBackground(new Color(220,220,220));
            }
        });

        jtextfEnd.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfEnd.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfEnd.setBackground(new Color(220,220,220));
            }
        });

        jtextfDataIni.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfDataIni.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfDataIni.setBackground(new Color(220,220,220));
            }
        });

        jtextLoginUser.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextLoginUser.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextLoginUser.setBackground(new Color(220,220,220));
            }
        });

        jtextfSenha.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfSenha.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfSenha.setBackground(new Color(220,220,220));
            }
        });

        jtextIdUser.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextIdUser.setBackground(new Color(220,220,220));
            }
        });
    }

    //Carregar os dados do banco de dados para a tabela de cadastro usuarios//
    public void carregarDados() {
        //Conectar ao banco de dados e obter os dados
        try (Connection conn = FabricaConexao.conectar()){
            String query = "SELECT id_usuario,nome_usuario,cpf_usuario,dataNasc_usuario," +
                    "end_usuario,email_usuario,tel_usuario,dataIni_usuario,login_usuario,perfil_usuario FROM usuarios";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            //Obter as colunas da tabela
            Vector<String> colunas = new Vector<>();
            colunas.add("ID");
            colunas.add("Nome");
            colunas.add("CPF");
            colunas.add("Data Nasc.");
            colunas.add("Endereço");
            colunas.add("Email");
            colunas.add("Telefone");
            colunas.add("Data Início");
            colunas.add("User");
            colunas.add("Perfil");

            //Obter os dados da tabela
            Vector<Vector<Object>> dados = new Vector<>();
            while (rs.next()) {
                Vector <Object> linha = new Vector<>();
                linha.add(rs.getString("id_usuario"));
                linha.add(rs.getString("nome_usuario"));
                linha.add(rs.getString("cpf_usuario"));
                linha.add(rs.getString("dataNasc_usuario"));
                linha.add(rs.getString("end_usuario"));
                linha.add(rs.getString("email_usuario"));
                linha.add(rs.getString("tel_usuario"));
                linha.add(rs.getString("dataIni_usuario"));
                linha.add(rs.getString("login_usuario"));
                linha.add(rs.getString("perfil_usuario"));
                dados.add(linha);
            }

            tabelaUsuario.setModel(new DefaultTableModel(dados,colunas));
            tabelaUsuario.setRowHeight(20);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados","Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Editar cadastro já existente
    public void editarCliente() {
        int id;
        String nome, cpf, dataNasc, email, telefone, endereco, dataIni, login, senha, perfil;

        id = Integer.parseInt(jtextIdUser.getText());
        nome = jtextfNome.getText();
        cpf = jtextfCpf.getText();
        dataNasc = jtextfDataNasc.getText();
        email = jtextfEmail.getText();
        telefone = jtextfTel.getText();
        endereco = jtextfEnd.getText();
        dataIni = jtextfDataIni.getText();
        login = jtextLoginUser.getText();
        senha = jtextfSenha.getText();
        perfil = jcbPerfil.getSelectedItem().toString();

        ModelUsuarios u = new ModelUsuarios();
        u.setIdUsuario(id);
        u.setNomeUsuario(nome);
        u.setCpfUsuario(cpf);
        u.setDataNascUsuario(dataNasc);
        u.setEmailUsuario(email);
        u.setTelUsuario(telefone);
        u.setEndUsuario(endereco);
        u.setDataIni(dataIni);
        u.setLoginUsuario(login);
        u.setSenhaUsuario(senha);
        u.setPerfilUsuario(perfil);

        UsuarioDAO dao = new UsuarioDAO();
        dao.EditarUsuario(u);
    }

    //Deleta os dados do banco de dados e da Jtable quando solicitado//
    public void deletarCliente() {
        int id;

        int conf = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);

        if (conf == JOptionPane.YES_OPTION) {
            id = Integer.parseInt(jtextIdUser.getText()); // Pega o id e converte pra string

            ModelUsuarios u = new  ModelUsuarios();
            u.setIdUsuario(id);

            UsuarioDAO dao = new UsuarioDAO();
            dao.DeletarUsuario(u);

            JOptionPane.showMessageDialog(null,"Usuário deletado com sucesso!");
        }
    }

    public void desabilita() {
        jtextfNome.setEnabled(false);
        jtextfCpf.setEnabled(false);
        jtextfDataNasc.setEnabled(false);
        jtextfEnd.setEnabled(false);
        jtextfEmail.setEnabled(false);
        jtextfTel.setEnabled(false);
        jtextfDataIni.setEnabled(false);
        jtextLoginUser.setEnabled(false);
        jtextfSenha.setEnabled(false);
        jcbPerfil.setEnabled(false);
    }

    public void habilita() {
        jtextfNome.setEnabled(true);
        jtextfCpf.setEnabled(true);
        jtextfDataNasc.setEnabled(true);
        jtextfEnd.setEnabled(true);
        jtextfEmail.setEnabled(true);
        jtextfTel.setEnabled(true);
        jtextfDataIni.setEnabled(true);
        jtextLoginUser.setEnabled(true);
        jtextfSenha.setEnabled(true);
        jcbPerfil.setEnabled(true);
    }

    public void limpaCampo() {
        jtextfNome.setText("");
        jtextfCpf.setText("");
        jtextfDataNasc.setText("");
        jtextfEnd.setText("");
        jtextfEmail.setText("");
        jtextfTel.setText("");
        jtextfDataIni.setText("");
        jtextLoginUser.setText("");
        jtextfSenha.setText("");
    }

}
