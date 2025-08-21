package exercicios.lista2013.cap2.ex27;

import exercicios.lista2013.cap2.ex19.Ponto2D;

public class Main {
    
    public static void main(String[] args) {
        
        Ponto2D p1 = new Ponto2D(3,4);
        Ponto2D p2 = new Ponto2D(7,-5);

        p1.setX(3);
        p1.setY(4);

        p2.setX(7);
        p2.setY(-5);
        
        Retangulo rec = new Retangulo(p1, p2);
        
        rec.showRetangulo();
        
        System.out.printf("Largura: %.2f\n", rec.largura());
        System.out.printf("Altura: %.2f\n", rec.altura());
        System.out.printf("Perímetro: %.2f\n", rec.perimetro());
        System.out.printf("Área: %.2f\n", rec.area());
        
    }
    
}
