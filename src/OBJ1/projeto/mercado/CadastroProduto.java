package projeto.mercado;

import javax.swing.*;
import java.awt.*;

public class CadastroProduto extends JFrame{
    
    private JButton btnCadastrar;
    private JLabel lblCodigo;
    private JTextField tfCodigo;
    private JLabel lblNome;
    private JTextField tfNome;
    private JComboBox<String> cbcategorias;
    private JLabel lblcategorias;
    private JLabel lblQuantidade;
    private JTextField tfQuantidade;
    private JLabel lblPreco;
    private JTextField tfPreco;
    private JLabel lblicon;
    private ImageIcon icon;
    
    public CadastroProduto() {
        
        setTitle("Cadastro Produtos");
        setSize(1000, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        
        lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(100, 50, 230, 50);
        add(lblCodigo);
        
        tfCodigo = new JTextField();
        tfCodigo.setBounds(100, 90, 230, 30);
        add(tfCodigo);
        
        String[] itens = {"Outros", "Verduras", "Frutas", "Congelada", "Açougue", "Padaria"};

        
        lblNome = new JLabel("Nome:");
        lblNome.setBounds(100, 120, 230, 50);
        add(lblNome);
        
        tfNome = new JTextField();
        tfNome.setBounds(100, 160, 230, 30);
        add(tfNome);
        
        
        lblcategorias = new JLabel("Categorias:");
        lblcategorias.setBounds(100, 190, 230, 50);
        add(lblcategorias);
        
        cbcategorias = new JComboBox<>(itens);
        cbcategorias.setBounds(100, 230, 230, 30);
        add(cbcategorias);
        
        lblQuantidade = new JLabel("Quantidade:");
        lblQuantidade.setBounds(100, 260, 230, 50);
        add(lblQuantidade);
        
        tfQuantidade = new JTextField();
        tfQuantidade.setBounds(100, 300, 230, 30);
        add(tfQuantidade);
        
        lblPreco = new JLabel("Preço:");
        lblPreco.setBounds(100, 330, 230, 50);
        add(lblPreco);
        
        tfPreco = new JTextField();
        tfPreco.setBounds(100, 370, 230, 30);
        add(tfPreco);
        
        btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(210, 410, 120, 30);
        btnCadastrar.setFocusPainted(false);
        btnCadastrar.setBackground(new Color(50, 100, 200));
        add(btnCadastrar);
        
        lblicon = new JLabel();
        icon = new ImageIcon(getClass().getResource("produtos.png"));
        Image image = icon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
        lblicon.setIcon(new ImageIcon(image));
        lblicon.setBounds(500, 60, 350, 350);
        add(lblicon);
        setVisible(true);

    };
    
}