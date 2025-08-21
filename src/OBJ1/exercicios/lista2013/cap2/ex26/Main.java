package exercicios.lista2013.cap2.ex26;

import exercicios.lista2013.cap2.ex19.Ponto2D;

public class Main {
    public static void main(String[] args) {
        
        Ponto2D p1 = new Ponto2D(3,4);
        Ponto2D p2 = new Ponto2D(7, -5);
        
        p1.setX(3);
        p1.setY(4);
        
        p2.setX(7);
        p2.setY(-5);

        Linha2D linha = new Linha2D(p1, p2); 
        
        linha.showLinha();
        
        System.out.printf("Comprimento da Linha: %.2f\n", linha.calcComp());
        
    }
    
}
