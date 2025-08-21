package projeto.mercado;

import java.awt.Color;
import javax.swing.*;

public class Login extends JFrame {
    
    private JButton btnlogar;
    private JLabel lblusuario;
    private JLabel lblsenha;
    private JTextField tfusu;
    private JPasswordField tfsenha;
    
    public Login() {
        
        setTitle("Login");
        setSize(500, 300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        
        lblusuario = new JLabel();
        lblusuario.setText("Usuário: ");
        lblusuario.setBounds(130, 30, 200, 50);
        add(lblusuario);
        
        tfusu = new JTextField();
        tfusu.setBounds(130, 70, 210, 30);
        add(tfusu);
        
        lblsenha = new JLabel();
        lblsenha.setText("Senha: ");
        lblsenha.setBounds(130, 100, 200, 50);
        add(lblsenha);
        
        tfsenha = new JPasswordField();
        tfsenha.setBounds(130, 140, 210, 30);
        add(tfsenha);
        
        btnlogar = new JButton();
        btnlogar.setText("Logar");
        btnlogar.setBounds(260, 190, 80, 30);
        btnlogar.setFocusPainted(false);
        btnlogar.setBackground(new java.awt.Color(50, 100, 200));
        add(btnlogar);
        
        btnlogar.addActionListener(e -> {
            String usuario = tfusu.getText();
            String senha = tfsenha.getText();
            
            // Usuário: admin
            // Senha: 123 
            
            if (usuario.equals("admin") && senha.equals("123")) {

                JOptionPane.showMessageDialog(null, "Login bem-sucedido!");
                new MenuPrincipal();
                
                dispose();
            } else {
                
                JOptionPane.showMessageDialog(null, "Usuário ou senha incorretos.");
                
            }
        });
        
        setVisible(true);
    }
    
}
