package exercicios.lista2013.cap2.ex27;

import exercicios.lista2013.cap2.ex19.Ponto2D;

public class Retangulo {
    
    private Ponto2D p1;
    private Ponto2D p2;
    
    public Retangulo(Ponto2D p1, Ponto2D p2){
        this.p1 = p1;
        this.p2 = p2;
    }
    
    public double largura(){
        return Math.abs(p1.getX() - p2.getX());
    }
    public double altura(){
        return Math.abs(p1.getY() - p2.getY());
    }
    
    public double perimetro(){
        return (altura() * 2) + (largura() * 2);
    }
    
    public double area(){
        return altura() * largura();
    }
    
        public void showRetangulo(){
        
        System.out.println("Ponto 1: ");
        p1.mostrarPonto();
        System.out.println("Ponto 2: ");
        p2.mostrarPonto();
        
    }
}
