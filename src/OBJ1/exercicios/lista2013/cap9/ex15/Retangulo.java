
package exercicios.lista2013.cap9.ex15;

import exercicios.lista2013.cap9.ex14.Ponto2D;
import exercicios.lista2013.cap9.ex14.ObjetoGeometrico;

public class Retangulo implements ObjetoGeometrico {
    
    private Ponto2D primeiroCanto, segundoCanto;
    
    public Retangulo(Ponto2D pc, Ponto2D sc){
        primeiroCanto = pc;
        segundoCanto = sc;
    }

    public Ponto2D getPrimeiroCanto() {
        return primeiroCanto;
    }

    public Ponto2D getSegundoCanto() {
        return segundoCanto;
    }

    public void setPrimeiroCanto(Ponto2D primeiroCanto) {
        this.primeiroCanto = primeiroCanto;
    }

    public void setSegundoCanto(Ponto2D segundoCanto) {
        this.segundoCanto = segundoCanto;
    }
    
    @Override
    public Ponto2D centro(){
        double coordX = (primeiroCanto.getX()+segundoCanto.getX()/2.0);
        double coordY = (primeiroCanto.getY()+segundoCanto.getY()/2.0);
        return new Ponto2D(coordX, coordY);
    }
    
    @Override
    public double calculaArea(){
        double ladoX = Math.abs(primeiroCanto.getX()-segundoCanto.getX());
        double ladoY = Math.abs(primeiroCanto.getY()-segundoCanto.getY());
        return ladoX*ladoY;
    }
    
    @Override
    public double calculaPerimetro(){
        double ladoX = Math.abs(primeiroCanto.getX()-segundoCanto.getX());
        double ladoY = Math.abs(primeiroCanto.getY()-segundoCanto.getY());
        return ladoX*2 + ladoY*2;
    }
    
    @Override
    public String toString(){
        return "Retângulo com cantos: "+primeiroCanto+" e "+segundoCanto;
    }
    
}
