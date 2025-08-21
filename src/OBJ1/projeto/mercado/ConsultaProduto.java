
package projeto.mercado;

import javax.swing.*;
import java.awt.*;

public class ConsultaProduto extends JFrame {
    
    private JButton btnBuscar;
    private JLabel lblCodigo;
    private JTextField tfCodigo;
    private JComboBox<String> cbcategorias;
    private JLabel lblcategorias;
    private JTable tabelaProdutos;
    private JScrollPane scrollPane;
    
    public ConsultaProduto(){
        
        setTitle("Consulta de Produtos");
        setSize(1000, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        
        lblCodigo = new JLabel("Pesquisar por Nome ou Cogigo:");
        lblCodigo.setBounds(100, 50, 230, 50);
        add(lblCodigo);
        
        tfCodigo = new JTextField();
        tfCodigo.setBounds(100, 90, 420, 30);
        add(tfCodigo);
        
        
        String[] itens = {"Todos", "Verduras", "Frutas", "Congelada", "Açougue", "Padaria"};

        
        lblcategorias = new JLabel("Filtro por Categorias:");
        lblcategorias.setBounds(550, 50, 230, 50);
        add(lblcategorias);
        
        cbcategorias = new JComboBox<>(itens);
        cbcategorias.setBounds(550, 90, 200, 30);
        add(cbcategorias);
        
        
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(780, 90, 120, 30);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBackground(new Color(50, 100, 200));
        add(btnBuscar);
        
         String[] colunas = {"Código", "Nome", "Categoria", "Preço", "Quantidade"};
        Object[][] dados = {
            {"001", "Alface", "Verduras", "R$ 3,50", "10"},
            {"002", "Banana", "Frutas", "R$ 1,20", "15"},
            {"003", "Frango Congelado", "Congelada", "R$ 7,80", "8"},
            {"004", "Carne Bovina", "Açougue", "R$ 22,00", "5"},
            {"005", "Pão Francês", "Padaria", "R$ 0,50", "30"}
        };
        
        tabelaProdutos = new JTable(dados, colunas);
        
        tabelaProdutos.getColumnModel().getColumn(0).setPreferredWidth(80); // Código
        tabelaProdutos.getColumnModel().getColumn(1).setPreferredWidth(260); // Nome
        tabelaProdutos.getColumnModel().getColumn(2).setPreferredWidth(150); // Categoria
        tabelaProdutos.getColumnModel().getColumn(3).setPreferredWidth(100); // Preço
        tabelaProdutos.getColumnModel().getColumn(4).setPreferredWidth(80); // Quantidade
        
        
        
        scrollPane = new JScrollPane(tabelaProdutos);
        scrollPane.setBounds(100, 140, 800, 300);
        add(scrollPane);
        
        setVisible(true);

        
    }
    
}
