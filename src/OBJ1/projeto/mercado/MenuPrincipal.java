package projeto.mercado;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPrincipal extends JFrame implements ActionListener {

    private JMenuItem cadastroCliente;
    private JMenuItem cadastroProduto;
    private JMenuItem consultaCliente;
    private JMenuItem consultaProduto;
    private JMenuItem gerenciarEstoque;

    public MenuPrincipal() {
        setTitle("Menu Principal - Sistema de Mercado");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JMenuBar menubar = new JMenuBar();
        menubar.setBounds(0, 0, 1000, 30);
        menubar.setBackground(Color.BLACK);
        menubar.setForeground(Color.WHITE);
        add(menubar);

        JMenu cadastro = new JMenu("Cadastro");
        cadastro.setForeground(Color.WHITE);
        cadastro.setBackground(Color.BLACK);
        menubar.add(cadastro);

        JMenu consulta = new JMenu("Consulta");
        consulta.setForeground(Color.WHITE);
        consulta.setBackground(Color.BLACK);
        menubar.add(consulta);

        JMenu estoque = new JMenu("Estoque");
        estoque.setForeground(Color.WHITE);
        estoque.setBackground(Color.BLACK);      
        menubar.add(estoque);

        cadastroCliente = new JMenuItem("Cliente");
        cadastroCliente.addActionListener(this);
        cadastroCliente.setForeground(Color.WHITE);
        cadastroCliente.setBackground(Color.BLACK); 
        cadastro.add(cadastroCliente);

        cadastroProduto = new JMenuItem("Produto");
        cadastroProduto.addActionListener(this);
        cadastroProduto.setForeground(Color.WHITE);
        cadastroProduto.setBackground(Color.BLACK); 
        cadastro.add(cadastroProduto);

        consultaCliente = new JMenuItem("Clientes");
        consultaCliente.addActionListener(this);
        consultaCliente.setForeground(Color.WHITE);
        consultaCliente.setBackground(Color.BLACK); 
        consulta.add(consultaCliente);

        consultaProduto = new JMenuItem("Produtos");
        consultaProduto.addActionListener(this);
        consultaProduto.setForeground(Color.WHITE);
        consultaProduto.setBackground(Color.BLACK); 
        consulta.add(consultaProduto);

        gerenciarEstoque = new JMenuItem("Gerenciar Estoque");
        gerenciarEstoque.addActionListener(this);
        gerenciarEstoque.setForeground(Color.WHITE);
        gerenciarEstoque.setBackground(Color.BLACK); 
        estoque.add(gerenciarEstoque);

        JLabel lblBoasVindas = new JLabel("Bem-vindo ao Sistema de Mercado!", SwingConstants.CENTER);
        lblBoasVindas.setFont(new Font("Arial", Font.BOLD, 18));
        lblBoasVindas.setBounds(0, 35, 1000, 30);
        add(lblBoasVindas);

        JPanel painelCarrinho = new JPanel();
        painelCarrinho.setBounds(20, 80, 600, 400);
        painelCarrinho.setBorder(BorderFactory.createTitledBorder(
    BorderFactory.createLineBorder(Color.BLACK), "Carrinho de Compras"));
        painelCarrinho.setLayout(null);
        add(painelCarrinho);

        String[][] dados = {
            {"Arroz", "2", "R$ 20.00"},
            {"Feijão", "1", "R$ 7.50"},
            {"Macarrão", "3", "R$ 12.00"},
            {"Óleo", "1", "R$ 8.50"}
        };
        String[] colunas = {"Produto", "Quantidade", "Preço"};

        JTable tabelaCarrinho = new JTable(dados, colunas);
        JScrollPane scrollCarrinho = new JScrollPane(tabelaCarrinho);
        scrollCarrinho.setBounds(10, 20, 580, 300);
        painelCarrinho.add(scrollCarrinho);

        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setBounds(20, 330, 50, 20);
        painelCarrinho.add(lblTotal);

        JLabel lblValorTotal = new JLabel("R$ 48.00");
        lblValorTotal.setBounds(70, 330, 100, 20);
        lblValorTotal.setFont(new Font("Arial", Font.BOLD, 14));
        painelCarrinho.add(lblValorTotal);

        JButton btnFinalizar = new JButton("Finalizar Pedido");
        btnFinalizar.setBounds(400, 330, 150, 30);
        btnFinalizar.setFocusPainted(false);
        btnFinalizar.setBackground(new Color(50, 100, 200));
        painelCarrinho.add(btnFinalizar);

        JPanel painelEntrada = new JPanel();
        painelEntrada.setBounds(650, 80, 300, 400);
        painelEntrada.setBorder(BorderFactory.createTitledBorder(
    BorderFactory.createLineBorder(Color.BLACK), "Adicionar Produto"));
        painelEntrada.setLayout(null);
        add(painelEntrada);

        JLabel lblProduto = new JLabel("Produto:");
        lblProduto.setBounds(20, 40, 100, 20);
        painelEntrada.add(lblProduto);

        JTextField txtProduto = new JTextField();
        txtProduto.setBounds(20, 70, 250, 30);
        painelEntrada.add(txtProduto);

        JLabel lblPreco = new JLabel("Preço:");
        lblPreco.setBounds(20, 120, 100, 20);
        painelEntrada.add(lblPreco);

        JTextField txtPreco = new JTextField();
        txtPreco.setBounds(20, 150, 250, 30);
        painelEntrada.add(txtPreco);

        JLabel lblQuantidade = new JLabel("Quantidade:");
        lblQuantidade.setBounds(20, 200, 100, 20);
        painelEntrada.add(lblQuantidade);

        JTextField txtQuantidade = new JTextField();
        txtQuantidade.setBounds(20, 230, 250, 30);
        painelEntrada.add(txtQuantidade);

        JButton btnAdicionar = new JButton("Adicionar ao Carrinho");
        btnAdicionar.setBounds(20, 300, 250, 30);
        btnAdicionar.setFocusPainted(false);
        btnAdicionar.setBackground(new Color(50, 100, 200));
        painelEntrada.add(btnAdicionar);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String comando = ae.getActionCommand();

        if (comando.equals("Cliente")) {
            new CadastroCliente().setVisible(true);
        } else if (comando.equals("Produto")) {
            new CadastroProduto().setVisible(true);
        } else if (comando.equals("Clientes")) {
            new ConsultaCliente().setVisible(true);
        } else if (comando.equals("Produtos")) {
            new ConsultaProduto().setVisible(true);
        } else if (comando.equals("Gerenciar Estoque")) {
            new Estoque().setVisible(true);
        }
    }

}
