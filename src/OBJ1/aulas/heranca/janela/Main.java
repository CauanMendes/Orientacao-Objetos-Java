package aulas.heranca.janela;

import java.awt.Color;
import javax.swing.JFrame;


public class Main {
    public static void main(String[] args) {
            Janela jl = new Janela();
            jl.setBackground(Color.yellow);
            jl.setVisible(true);
            jl.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            
    }
}
