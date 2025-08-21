package aulas.polimorfismo.interface_;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Empregado emp1 = new Assalariado("Carlos", "741.658.963-25", 16000);
        Empregado emp2 = new Assalariado("Joana", "741.123.963-25", 20000);
        
        Boleto b1 = new Boleto("SAEB", 250.0);
        Boleto b2 = new Boleto("CPFL", 1250.0);
        
        ArrayList<Pagavel> obrigacoes = new ArrayList<>();
        
        obrigacoes.add(emp1);
        obrigacoes.add(emp2);
        obrigacoes.add(b1);
        obrigacoes.add(b2);
        
        System.out.println("PROCESSAMENTO DE CAIXA - SEMANAL");
        
        double valorTotal = 0;
        
        for (int i = 0; i < obrigacoes.size(); i++) {
            System.out.println(obrigacoes.get(i).getDescricao() + " ----- " + obrigacoes.get(i).getValor());
            
            valorTotal += obrigacoes.get(i).getValor();
        }
        System.out.println("Valor Total: " + valorTotal);
        
    }
}
