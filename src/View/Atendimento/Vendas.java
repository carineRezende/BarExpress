package View.Atendimento;

import Controller.ClienteDAO;
import Controller.UsuarioDAO;
import DAO.FabricaConexao;
import Model.ModelClientes;
import Model.ModelUsuarios;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Vendas extends JFrame {

    private JButton novaVendaButton;
    private JButton finalizarVendaButton;
    private JButton sairButton;
    private JTextField jtextfDataVenda;
    private JTextField jtextfCodVenda;
    private JComboBox jfbcVendedor;
    private JRadioButton jfrbPix;
    private JRadioButton jfrbCredito;
    private JRadioButton jfrbDebito;
    private JRadioButton jfrbBoleto;
    private JTextField jtextfCodProd;
    private JTextField jtextfDesconto;
    private JComboBox jfbcDescProd;
    private JTextField jtextfAcrescimo;
    private JTextField jtextfQuantidade;
    private JComboBox jfbcCliente;
    private JTextField jtextfValorUni;
    private JPanel painelVendas;
    private JPanel painelTopo;
    private JPanel painelMeio;
    private JPanel painelInf;
    private JPanel painelLado;
    private JButton inserirButton;
    private JLabel jlbItem;
    private JLabel jlbTotal;
    private StringBuilder itensSelecionados;

    double acumulado = 0.0;

    public Vendas() {

        setTitle("Vendas");
        setSize(1000,400);
        setContentPane(painelVendas);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        preencheComboClientes();
        preencherComboProdutos();
        preencheComboVendedores();
        itensSelecionados = new StringBuilder("Itens Selecionados:<br>");

        jfbcDescProd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            String nomeSelecionado = (String) jfbcDescProd.getSelectedItem();

                if (nomeSelecionado != null) {
                    try{
                        String sql = "SELECT precoVenda_prod FROM produtos WHERE desc_prod = ?";
                        PreparedStatement ps = FabricaConexao.conectar().prepareStatement(sql);
                        ps.setString(1,nomeSelecionado);
                        ResultSet rs = ps.executeQuery();

                            if (rs.next()) {
                                double preco = rs.getDouble("precoVenda_prod");
                                jtextfValorUni.setText(String.format("%.2f",preco));
                            } else {
                                jtextfValorUni.setText("Não encontrado.");
                            }
                        rs.close();
                        ps.close();
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null,
                                "Erro ao buscar preço: " + ex.getMessage());
                    }
                }
            }
        });

        inserirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String item = (String) jfbcDescProd.getSelectedItem();
                String item2 = (String) jtextfValorUni.getText();
                String valorTexto = jtextfValorUni.getText();//Para obter o valor do produto

                    if (!valorTexto.isEmpty()) {

                        valorTexto = valorTexto.replace(",","."); //Substitui a virgula pelo ponto
                        double valorDouble = Double.parseDouble(valorTexto); //Converte a string de entrada para double (não da pra fazer calculo com string)
                        acumulado += valorDouble; //Soma ao valor acumulado
                        jlbTotal.setText("Valor Total: " + acumulado); // Atualiza o JLabel com o valor acumulado
                        jtextfValorUni.setText(""); //Limpa o textfield para o próximo valor
                        //Adiciona o novo item ao StringBuiler
                        itensSelecionados.append(item).append("<br>");
                        itensSelecionados.append(item2).append("<br>");
                        //Atualiza o JLabel (usando HTML para formatação)
                        jlbItem.setText("<html>" + itensSelecionados.toString() + "</html>");

                    } else {

                        JOptionPane.showMessageDialog(null,"Por favor, insira um valor.");
                    }
            }
        });
    }

    private void preencheComboClientes() {
        try {
            ModelClientes cliente = new ModelClientes();
            ClienteDAO cli = new ClienteDAO();
            ResultSet rs = cli.ListaClientes();
            ArrayList<String> ListaClientes = new ArrayList<>();
            while (rs.next()) {
                cliente.setNomeCliente(rs.getNString("nome_cliente"));
                cliente.setCpfCliente(rs.getNString("cpf_cliente"));
                ListaClientes.add(cliente.getNomeCliente() + " - " + cliente.getCpfCliente());
            }

            for (String percorrer : ListaClientes) {
                jfbcCliente.addItem(percorrer);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void preencherComboProdutos() {
        try {
            String sql = "SELECT desc_prod FROM produtos";
            PreparedStatement ps = FabricaConexao.conectar().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    jfbcDescProd.addItem(rs.getString("desc_prod"));
                }
                rs.close();
                ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar produto." + e.getMessage());
        }
    }

    private void preencheComboVendedores() {
        try {
            UsuarioDAO usu = new UsuarioDAO();
            ResultSet rs = usu.FiltroVendedores();
            ArrayList<String> FiltroVendedores = new ArrayList<>();
            while (rs.next()) {
                ModelUsuarios vendedor = new ModelUsuarios();
                vendedor.setNomeUsuario(rs.getNString("nome_usuario"));
                vendedor.setCpfUsuario(rs.getNString("cpf_usuario"));
                FiltroVendedores.add(vendedor.getNomeUsuario() + " - " + vendedor.getCpfUsuario());
            }

            for (String percorrer : FiltroVendedores) {
                jfbcVendedor.addItem(percorrer);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
