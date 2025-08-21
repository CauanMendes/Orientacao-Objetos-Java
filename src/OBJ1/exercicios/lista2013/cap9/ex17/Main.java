
package exercicios.lista2013.cap9.ex17;

import exercicios.lista2013.cap9.ex17.*;

public class Main {
    public static void main(String[] args) {
        Ponto2D p1 = new Ponto2D(3,5);
        Ponto2D p2 = new Ponto2D(8,10);
        
        Retangulo r1 = new Retangulo(p1, p2);
        
        System.out.println(r1.calculaArea());
        System.out.println(r1.calculaPerimetro());
        System.out.println(r1.centro());
        
        System.out.println(r1.toString());
    }
}
