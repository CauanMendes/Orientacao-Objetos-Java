package exercicios.lista2013.cap9.ex14;

public class Ponto2D {
    
    private double x, y;

    public Ponto2D(double x, double y) {
        setY(y);
        setX(x);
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
    
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
    
}