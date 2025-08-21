
package projeto.mercado;

import javax.swing.*;
import java.awt.*;

public class Estoque extends JFrame {
    private JButton btnBuscar;
    private JButton btnSalvar;
    private JLabel lblBuscar;
    private JTextField tfBuscar;
    private JTextField tfid;
    private JLabel lblid;
    private JTable tabelaProdutos;
    private JScrollPane scrollPane;
    private JLabel lblQuantidade;
    private JTextField tfQuantidade;
    
    public Estoque(){
        
        setTitle("Alterar Estoque");
        setSize(1000, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        
        lblBuscar = new JLabel("Pesquisar por Nome ou Cogigo:");
        lblBuscar.setBounds(100, 50, 230, 50);
        add(lblBuscar);
        
        tfBuscar = new JTextField();
        tfBuscar.setBounds(100, 90, 290, 30);
        add(tfBuscar);
        
        lblid = new JLabel("Codigo Produto:");
        lblid.setBounds(620, 100, 230, 50);
        add(lblid);
        
        tfid = new JTextField();
        tfid.setBounds(620, 140, 200, 30);
        add(tfid);
        
        lblQuantidade = new JLabel("Quantidade:");
        lblQuantidade.setBounds(620, 170, 230, 50);
        add(lblQuantidade);
        
        tfQuantidade = new JTextField();
        tfQuantidade.setBounds(620, 210, 200, 30);
        add(tfQuantidade);
        
        
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(400, 90, 100, 30);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBackground(new Color(50, 100, 200));
        add(btnBuscar);
        
        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(720, 250, 100, 30);
        btnSalvar.setFocusPainted(false);
        btnSalvar.setBackground(new Color(50, 100, 200));
        add(btnSalvar);
        
         String[] colunas = {"Código", "Nome", "Quantidade"};
        Object[][] dados = {
            {"001", "Alface", "10"},
            {"002", "Banana", "15"},
            {"003", "Frango Congelado", "8"},
            {"004", "Carne Bovina", "5"},
            {"005", "Pão Francês", "30"}
        };
        
        tabelaProdutos = new JTable(dados, colunas);
        
        tabelaProdutos.getColumnModel().getColumn(0).setPreferredWidth(70); // Código
        tabelaProdutos.getColumnModel().getColumn(1).setPreferredWidth(250); // Nome
        tabelaProdutos.getColumnModel().getColumn(2).setPreferredWidth(80); // Quantidade

        
        
        
        scrollPane = new JScrollPane(tabelaProdutos);
        scrollPane.setBounds(100, 140, 400, 300);
        add(scrollPane);
        
        setVisible(true);

        
    }
    
}
