package View;

import View.Atendimento.ConsultaPreco;
import View.Atendimento.Vendas;
import View.Cadastros.Clientes;
import View.Cadastros.Fornecedores;
import View.Cadastros.Produtos;
import View.Cadastros.Usuarios;
import View.Operacional.Estoque;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaPrincipal extends JFrame{
    private JPanel painelPrincipal;
    private JPanel jpanelTopo;
    private JMenuBar jmbar;
    public  JMenu jmCadastros;
    private JMenu jmAtendimento;
    private JMenu jmSair;
    private JPanel jpainelImagem;
    private JMenuItem jmiSair;
    private JMenuItem jmiClientes;
    private JMenuItem jmiProdutos;
    public JMenu jmFinancas;
    private JMenu jmOperacional;
    private JMenuItem jmiFornecedores;
    private JMenuItem jmiUsuarios;
    private JMenuItem jmiConsultaPreco;
    private JMenuItem jmiVendas;
    private JMenuItem jmiPlanoFidelidade;
    private JMenuItem jmiContasPagar;
    private JMenuItem jmiContasReceber;
    private JMenuItem jmiFluxoCaixa;
    private JMenuItem jmiEstoque;
    private JMenuItem jmiPedidos;
    private JMenuItem jmiRelatorios;
    private JMenuItem jmiMarketing;

    public TelaPrincipal() {

        setTitle("Tela Principal");
        setSize(1095, 800);
        setContentPane(painelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        jmiClientes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Clientes();
            }
        });

        jmiProdutos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { new Produtos(); }
        });

        jmiFornecedores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { new Fornecedores();}
        });

        jmiUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { new Usuarios();}
        });

        jmiVendas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { new Vendas(); }
        });

        jmiConsultaPreco.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { new ConsultaPreco(); }
        });

        jmiEstoque.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Estoque();
            }
        });

        jmiSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int resposta = JOptionPane.showConfirmDialog(null,
                        "Deseja Sair?",
                        "Saída do Sistema.", JOptionPane.YES_NO_OPTION);

                if (resposta == JOptionPane.YES_OPTION) {
                    System.exit(0); // se a opção escolhida pelo usuário for sim, ele mata o processo do projeto
                } else {
                    JOptionPane.showMessageDialog(null, "Obrigado por continuar!");
                }
            }
        });
    }
}

