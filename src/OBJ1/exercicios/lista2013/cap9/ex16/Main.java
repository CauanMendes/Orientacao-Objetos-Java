
package exercicios.lista2013.cap9.ex16;

import exercicios.lista2013.cap9.ex14.*;
import exercicios.lista2013.cap9.ex16.*;

public class Main {
    public static void main(String[] args) {
        Ponto2D p1 = new Ponto2D(3,5);
        Ponto2D p2 = new Ponto2D(6,5);
        Ponto2D p3 = new Ponto2D(1,10);
        Ponto2D p4 = new Ponto2D(8,10);
        
        Trapezio q1 = new Trapezio(p3, p4, p1, p2);
        
        System.out.println("Área: "+q1.calculaArea());
        System.out.println("Perimetro: "+q1.calculaPerimetro());
        System.out.println("Centro: "+q1.centro());
        
        System.out.println(q1);
    }
}
