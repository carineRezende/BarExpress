package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import Controller.LoginDAO;
import Model.ModelUsuarios;

public class Login extends JFrame {

    public JPanel loginPrincipal;
    private JPanel painelTopo;
    private JPanel painelRight;
    private JTextField jtextfLogin;
    private JPasswordField jpwfSenha;
    private JButton jbLogar;
    private JButton jbSair;
    private JComboBox comboBox1;

    public Login() {

        jbLogar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String login = jtextfLogin.getText(); //captura o que é digitado no login e joga dentro da variável
                String senha = new String(jpwfSenha.getPassword());
                String perfil = String.valueOf(comboBox1.getSelectedItem()); //captura o que for selecionado no combo box e deixa marcado na caixa, converte para string e joga na variavael
                LoginDAO loginDAO = new LoginDAO();
                ModelUsuarios resultado = loginDAO.validarLogin(login, senha, perfil);

                if (resultado!=null) {

                    System.out.println("Login Bem-Sucedido!");

                    JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(loginPrincipal);
                    frame.dispose();
                    SwingUtilities.invokeLater(() -> {
                        TelaPrincipal tela = new TelaPrincipal();

                        if (resultado.getPerfilUsuario().equals("Usuário") || resultado.getPerfilUsuario().equals("Vendedor")) {
                            tela.jmCadastros.setEnabled(false);
                            tela.jmFinancas.setEnabled(false);
                            tela.setVisible(true);

                        } else {
                            tela.setVisible(true);
                        }
                    });

                } else {

                    System.out.println("Usuário ou senha inválidos!");
                    jtextfLogin.requestFocus();
                    jtextfLogin.setText("");
                    jpwfSenha.setText("");
                    JOptionPane.showMessageDialog(null, "Login ou Senha Incorretos!");
                }
            }
        });

        jtextfLogin.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtextfLogin.setBackground(new Color(220,220,220)); //Gainsboro
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtextfLogin.setBackground(new Color(192,192,192)); //Silver
            }
        });

        jpwfSenha.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jpwfSenha.setBackground(new Color(220,220,220)); //Gainsboro
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jpwfSenha.setBackground(new Color(192,192,192)); //Silver
            }
        });

        jbSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Saindo da Aplicação!");
                System.exit(0);
            }
        });
    }
}
