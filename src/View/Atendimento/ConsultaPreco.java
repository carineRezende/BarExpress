package View.Atendimento;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.ResultSet;
import java.sql.SQLException;

import Controller.ConsultaPrecoDAO;

public class ConsultaPreco extends JFrame {
    private JPanel painelTopo;
    private JPanel painelInf;
    private JTextField jtxtfCodProd;
    private JButton buscarButton;
    private JButton sairButton;
    private JPanel painelPrincipal;
    private JTextField jtxtfNomeProd;
    private JTextField jtxtPrecoProd;

    public ConsultaPreco() {

        setTitle("Preços");
        setSize(500,250);
        setContentPane(painelPrincipal);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        jtxtPrecoProd.setEnabled(false);
        jtxtfNomeProd.setEnabled(false);

        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPreco();
            }
        });

        sairButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {dispose();}
        });

        jtxtfCodProd.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                jtxtfCodProd.setBackground(new Color(196,196,196));
            }

            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                jtxtfCodProd.setBackground(new Color(220,220,220));
            }
        });
    }

    public void buscarPreco() {
        String id = jtxtfCodProd.getText();
        System.out.println("ID recebido para busca: '" + id + "'");

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe um ID.");
            return;
        }

        try {
            ConsultaPrecoDAO dao = new ConsultaPrecoDAO();
            ResultSet rs = dao.FiltroPreco(id);
            if (rs != null && rs.next()) {
                String nome = rs.getString("desc_prod");
                double preco = rs.getDouble("precoVenda_prod");
                jtxtfNomeProd.setText(nome);
                jtxtPrecoProd.setText(String.valueOf(preco));
            } else {
                jtxtfNomeProd.setText("Nome não encontrado.");
                jtxtPrecoProd.setText("Produto não encontrado.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao buscar preço: " + e.getMessage());

        }
    }
}
