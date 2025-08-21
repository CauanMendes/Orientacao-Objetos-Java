package projeto.mercado;

import javax.swing.*;
import java.awt.*;


public class CadastroCliente extends JFrame{
    
    private JButton btncadastrar;
    private JLabel lblusuario;
    private JTextField tfusu;
    private JLabel lblsenha;
    private JTextField tfsenha;
    private JLabel lblnome;
    private JTextField tfnome;
    private JLabel lblcpf;
    private JTextField tfcpf;
    private JLabel lblfone;
    private JTextField tffone;
    private JLabel lblicon;
    private ImageIcon icon;
    
        private JRadioButton rbMasculino, rbFeminino;  // Declaração dos radio buttons
    private ButtonGroup groupGenero;  // Para agrupar os botões de rádio
    
    public CadastroCliente() {
        
        setTitle("Cadastro Cliente");
        setSize(1000, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        
        lblnome = new JLabel();
        lblnome.setText("Nome: ");
        lblnome.setBounds(100, 50, 230, 50);
        add(lblnome);
        
        tfnome = new JTextField();
        tfnome.setBounds(100, 90, 230, 30);
        add(tfnome);
        
        lblcpf = new JLabel();
        lblcpf.setText("CPF: ");
        lblcpf.setBounds(100, 120, 230, 50);
        add(lblcpf);
        
        tfcpf = new JTextField();
        tfcpf.setBounds(100, 160, 230, 30);
        add(tfcpf);
        
        lblfone = new JLabel();
        lblfone.setText("Telefone: ");
        lblfone.setBounds(100, 190, 230, 50);
        add(lblfone);
        
        tffone = new JTextField();
        tffone.setBounds(100, 230, 230, 30);
        add(tffone);
        
        
        lblusuario = new JLabel();
        lblusuario.setText("Usuário: ");
        lblusuario.setBounds(100, 260, 230, 50);
        add(lblusuario);
        
        tfusu = new JTextField();
        tfusu.setBounds(100, 300, 230, 30);
        add(tfusu);
        
        lblsenha = new JLabel();
        lblsenha.setText("Senha: ");
        lblsenha.setBounds(100, 330, 230, 50);
        add(lblsenha);
        
        tfsenha = new JTextField();
        tfsenha.setBounds(100, 370, 230, 30);
        add(tfsenha);
        
        // Adicionando o grupo de botões de rádio
        JLabel lblGenero = new JLabel("Gênero:");
        lblGenero.setBounds(100, 410, 230, 30);
        add(lblGenero);

        rbMasculino = new JRadioButton("Masculino");
        rbMasculino.setBounds(100, 440, 100, 30);
        rbMasculino.setFocusPainted(false);
        add(rbMasculino);
        
        rbFeminino = new JRadioButton("Feminino");
        rbFeminino.setBounds(210, 440, 100, 30);
        rbFeminino.setFocusPainted(false);
        add(rbFeminino);
        
        // Agrupar os botões de rádio para garantir que apenas um seja selecionado
        groupGenero = new ButtonGroup();
        groupGenero.add(rbMasculino);
        groupGenero.add(rbFeminino);
        
        
        btncadastrar = new JButton();
        btncadastrar.setText("Cadastrar");
        btncadastrar.setBounds(210, 480, 120, 30);
        btncadastrar.setFocusPainted(false);
        btncadastrar.setBackground(new java.awt.Color(50, 100, 200));
        add(btncadastrar);
        
        lblicon = new JLabel();
        icon = new ImageIcon(getClass().getResource("clientes.png"));
        Image image = icon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
        lblicon.setIcon(new ImageIcon(image));
        lblicon.setBounds(500, 75, 350, 350);
        add(lblicon);
        
        setVisible(true);
    }
    
}
