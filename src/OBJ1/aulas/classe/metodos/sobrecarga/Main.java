package aulas.classe.metodos.sobrecarga;

import aulas.classe.modificadores.estatico.CalculadorDePontos;

public class Main {
    public static void main(String[] args) {
        
        Ponto p = new Ponto(5.0, 5.0);
        Ponto origem = new Ponto();
        
        p.setX(13.0); 
        p.setY(13.0);
        
        Ponto k = new Ponto("x", 15.0);
        Ponto o = new Ponto("y", 15.0);
        
        System.out.println(CalculadorDePontos.CalculadorDistanciaPontos(p, origem));
        
    }
}
