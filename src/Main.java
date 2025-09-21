import View.Login;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        JFrame l = new JFrame();
        l.setContentPane(new Login().loginPrincipal);
        l.setSize(350,350);
        l.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); // fechar a tela
        l.setLocationRelativeTo(null); // para tela aparecer no meio no visor
        l.setVisible(true);
    }
}