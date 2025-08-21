package exercicios.lista2013.cap4.ex19;
import exercicios.lista2013.cap2.ex19.Ponto2D;

public class Linha2D {
    private Ponto2D p1;
    private Ponto2D p2;

    public Linha2D(Ponto2D p1, Ponto2D p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Linha2D() {
        p1 = new Ponto2D(0.0, 0.0);
        p2 = new Ponto2D(0.0, 0.0);
    }
    
    public Linha2D(Ponto2D p1){
        p2 = new Ponto2D(0.0, 0.0);
        this.p1 = p1;
        
    }
    
    public Linha2D(double x1, double y1, double x2, double y2){
        p1 = new Ponto2D(x1, y1);
        p2 = new Ponto2D(x2, y2);
    }
    
    
    
    public double calcComp(){
        double dx = p2.getX() - p1.getX();
        double dy = p2.getY() - p1.getY();
        return Math.sqrt((dx * dx) + (dy * dy));
    }
    
    public void showLinha(){
        
        System.out.println("=-=-=-=-=-=-=-=-=-=--=-=");
        System.out.println("Ponto 1: ");
        p1.mostrarPonto();
        System.out.println("Ponto 2: ");
        p2.mostrarPonto();
        System.out.println("=-=-=-=-=-=-=-=-=-=--=-=");
        
    }
}
