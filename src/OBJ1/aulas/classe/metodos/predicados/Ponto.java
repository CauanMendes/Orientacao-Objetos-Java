package aulas.classe.metodos.predicados;

public class Ponto {
    
    
    private double x, y;
    private boolean xPositivo, yPositivo;

    public Ponto(double x, double y) {
        setX(x);
        setY(y);

    }
    
    

    public boolean isXPositivo() {
        return xPositivo;
    }

    public boolean isYPositivo() {
        return yPositivo;
    }

    public double getX() {
        return x;
        
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
        setXPositivo(x >= 0);
    }

    public void setY(double y) {
        this.y = y;
        setYPositivo(y >= 0);
    }

    private void setXPositivo(boolean xPositivo) {
        this.xPositivo = xPositivo;
    }

    private void setYPositivo(boolean yPositivo) {
        this.yPositivo = yPositivo;
    }
    
    
    
    
    
}
