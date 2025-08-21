
package exercicios.lista2013.cap9.ex15;

import exercicios.lista2013.cap9.ex14.*;

public class Main {
    public static void main(String[] args) {
        Ponto2D p1 = new Ponto2D(3,5);
        Ponto2D p2 = new Ponto2D(8,10);
        
        Quadrado q1 = new Quadrado(p1, p2);
        
        System.out.println(q1.calculaArea());
        System.out.println(q1.calculaPerimetro());
        System.out.println(q1.centro());
        
        System.out.println(q1);
    }
}
