
package projeto.mercado;

import java.awt.*;
import javax.swing.*;

public class ConsultaCliente extends JFrame {

   private JButton btnBuscar;
    private JLabel lblCodigo;
    private JTextField tfCodigo;
    private JTable tabelaProdutos;
    private JScrollPane scrollPane;
    
    public ConsultaCliente(){
        
        setTitle("Consulta de Produtos");
        setSize(1000, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        
        lblCodigo = new JLabel("Pesquisar por Nome ou CPF:");
        lblCodigo.setBounds(100, 50, 230, 50);
        add(lblCodigo);
        
        tfCodigo = new JTextField();
        tfCodigo.setBounds(100, 90, 600, 30);
        add(tfCodigo);
        
        
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(730, 90, 170, 30);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBackground(new Color(50, 100, 200));
        add(btnBuscar);
        
         String[] colunas = {"Nome", "CPF", "Telefone", "Usuário", "Senha"};
        Object[][] dados = {
            {"João Silva", "123.456.789-00", "(11) 91234-5678", "joao", "****"},
            {"Maria Oliveira", "234.567.890-11", "(21) 93456-7890", "maria", "****"},
            {"Carlos Souza", "345.678.901-22", "(31) 94567-8901", "carlos", "****"},
            {"Ana Santos", "456.789.012-33", "(41) 95678-9012", "ana", "****"},
            {"Lucas Pereira", "567.890.123-44", "(51) 96789-0123", "lucas", "****"}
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
