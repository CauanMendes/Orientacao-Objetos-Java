package aulas.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class JanelaA extends JFrame implements ActionListener{
    
    private JLabel labelID;
    private JTextField campoID;
    private JButton excluir;
    private JButton salvar;

    public JanelaA() {
        
        setTitle("Janela A ");
        setSize(500, 250);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        
        labelID = new JLabel();
        labelID.setText("ID: ");
        labelID.setBounds(50, 50, 50, 25);
        add(labelID);
        
        campoID = new JTextField();
        campoID.setBounds(80, 50, 300, 25);
        add(campoID);
        
        excluir = new JButton();
        excluir.setText("Excluir");
        excluir.setBounds(290, 165, 80, 25);
        excluir.addActionListener(this);
        add(excluir);
        
        salvar = new JButton();
        salvar.setText("Salvar");
        salvar.setBounds(380, 165, 80, 25);
        salvar.addActionListener(this);
        add(salvar);
        
        
        
        
        setVisible(true);
    }
    
     public static void main(String[] args) {
        JanelaA j1 = new JanelaA();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        
        if(ae.getActionCommand().equals("Excluir")){
            campoID.setText("");
        }else if(ae.getActionCommand().equals("Salvar")){
            System.out.println(campoID.getText());
            campoID.setText("");
        }
        
    }
    
}
