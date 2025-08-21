
package exercicios.lista2013.cap9.ex16;
import exercicios.lista2013.cap9.ex14.Ponto2D;
import exercicios.lista2013.cap9.ex14.ObjetoGeometrico;

public class Trapezio implements ObjetoGeometrico{
    private Ponto2D bMaiorP1, bMaiorP2, bMenorP1, bMenorP2;

    public Trapezio(Ponto2D bMaiorP1, Ponto2D bMaiorP2, Ponto2D bMenorP1, Ponto2D bMenorP2) {
        setbMaiorP1(bMaiorP1);
        setbMaiorP2(bMaiorP2);
        setbMenorP1(bMenorP1);
        setbMenorP2(bMenorP2);
    }

    public Ponto2D getbMaiorP1() {
        return bMaiorP1;
    }

    public void setbMaiorP1(Ponto2D bMaiorP1) {
        this.bMaiorP1 = bMaiorP1;
    }

    public Ponto2D getbMaiorP2() {
        return bMaiorP2;
    }

    public void setbMaiorP2(Ponto2D bMaiorP2) {
        this.bMaiorP2 = bMaiorP2;
    }

    public Ponto2D getbMenorP1() {
        return bMenorP1;
    }

    public void setbMenorP1(Ponto2D bMenorP1) {
        this.bMenorP1 = bMenorP1;
    }

    public Ponto2D getbMenorP2() {
        return bMenorP2;
    }

    public void setbMenorP2(Ponto2D bMenorP2) {
        this.bMenorP2 = bMenorP2;
    }

    private double calcularDistancia(Ponto2D p1, Ponto2D p2) {
        return Math.sqrt(Math.pow(p2.getX() - p1.getX(), 2) + Math.pow(p2.getY() - p1.getY(), 2));
    }

    @Override
    public Ponto2D centro() {
        double xCentro = (bMaiorP1.getX() + bMaiorP2.getX() + bMenorP1.getX() + bMenorP2.getX()) / 4;
        double yCentro = (bMaiorP1.getY() + bMaiorP2.getY() + bMenorP1.getY() + bMenorP2.getY()) / 4;
        return new Ponto2D(xCentro, yCentro);
    }

    @Override
    public double calculaArea() {
        double baseMaior = calcularDistancia(bMaiorP1, bMaiorP2);
        double baseMenor = calcularDistancia(bMenorP1, bMenorP2);
        double altura = Math.abs(bMaiorP1.getY() - bMenorP1.getY());
        return ((baseMaior + baseMenor) * altura) / 2;
    }

    @Override
    public double calculaPerimetro() {
        double baseMaior = calcularDistancia(bMaiorP1, bMaiorP2);
        double baseMenor = calcularDistancia(bMenorP1, bMenorP2);
        double lado1 = calcularDistancia(bMaiorP1, bMenorP1);
        double lado2 = calcularDistancia(bMaiorP2, bMenorP2);
        return baseMaior + baseMenor + lado1 + lado2;
    }
    
    @Override
    public String toString(){
        return "Lados do Trapezio \nBase maior Ponto 1: "+getbMaiorP1()+"\nBase maior Ponto 2: "+getbMaiorP2()+"\nBase menor Ponto 1: "+getbMenorP1()+"\nBase menor Ponto 2: "+getbMenorP2();
    }
    
}
