package aulas.classe.autoreferencia;

public class Ponto {
    
    public void imprimirA(double x, double y){
        // parâmetros ocultam campos de mesmo nome
        System.out.println("(" + x + "," + y + ")");
    }
    
    public void imprimirB(double x, double y){
        // a várivel local "sombreia" o atributo/campo no escopo do método
        System.out.println("(" + this.x + "," + this.y + ")");
    }
    
    private double x, y;

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
    
    
    
}
