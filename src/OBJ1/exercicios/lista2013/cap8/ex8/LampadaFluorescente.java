package exercicios.lista2013.cap8.ex8;

import exercicios.lista2013.cap2.ex7.Lampada;

public class LampadaFluorescente extends Lampada{
    
    private double comprimento;

    public LampadaFluorescente(double comprimento) {
        super();
        this.comprimento = comprimento;
    }
    
    public double getComprimento() {
        return comprimento;
    }

    public void setComprimento(double comprimento) {
        this.comprimento = comprimento;
    }
    
    @Override
    public void mostraEstado(){
        super.mostraEstado();
        System.out.println("E tem " + comprimento + " centimentros de comprimento");
        
    }
    
}
