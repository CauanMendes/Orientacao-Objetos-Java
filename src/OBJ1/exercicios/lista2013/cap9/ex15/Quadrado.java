
package exercicios.lista2013.cap9.ex15;

import exercicios.lista2013.cap9.ex14.Ponto2D;

public class Quadrado extends Retangulo{

    public Quadrado(Ponto2D pc, Ponto2D sc) {
        super(pc, sc);
    }

    @Override
    public String toString() {
        return "Quadrado com cantos "+getPrimeiroCanto()+ " e "+getSegundoCanto();
    }
    
    
}
