package exercicios.lista2013.cap2.ex19;

public class Ponto2D {
    
    private double x, y;

    public Ponto2D(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    
    public double getX() {
        return x;
    }
    
    public double getY() {
        return y;
    }
    
    public void setX(double numero) {
        x = numero;
    }
    
    public void setY(double numero) {
        y = numero;
    }
    
    public void mostrarPonto() {
        System.out.println("(" + x + "," + y + ")");
    }
    
}