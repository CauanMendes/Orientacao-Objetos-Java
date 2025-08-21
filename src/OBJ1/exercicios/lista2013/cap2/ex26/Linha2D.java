
         
package exercicios.lista2013.cap2.ex26;

import exercicios.lista2013.cap2.ex19.Ponto2D;

public class Linha2D {
    
    private Ponto2D ponto1;
    private Ponto2D ponto2;
    
    public Linha2D(Ponto2D ponto1, Ponto2D ponto2){
        this.ponto1 = ponto1;
        this.ponto2 = ponto2;
    }
    
    public double calcComp(){
        double dx = ponto2.getX() - ponto1.getX();
        double dy = ponto2.getY() - ponto1.getY();
        return Math.sqrt((dx * dx) + (dy * dy));
    }
    
    public void showLinha(){
        
        System.out.println("Ponto 1: ");
        ponto1.mostrarPonto();
        System.out.println("Ponto 2: ");
        ponto2.mostrarPonto();
        
    }
}
