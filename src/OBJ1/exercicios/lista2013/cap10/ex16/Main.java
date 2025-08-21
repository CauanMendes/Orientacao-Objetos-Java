package exercicios.lista2013.cap10.ex16;

import exercicios.lista2013.cap10.ex10.*;

public class Main {
    public static void main(String[] args) {
        MatrizDeDoubles ma1 = new MatrizDeDoubles(5, 4);
        MatrizDeDoubles ma2 = new MatrizDeDoubles(5, 3);
        MatrizDeDoubles ma3 = new MatrizDeDoubles(5, 3);
        
        
        System.out.println(ma2.eIgual(ma3));
        System.out.println(ma2.eIgual(ma1));
        ma3.setDouble(4, 2, 15.3);
        ma3.setDouble(0, 1, 13.25);
        System.out.println(ma2.eIgual(ma3));
        
        
        

    }
}
