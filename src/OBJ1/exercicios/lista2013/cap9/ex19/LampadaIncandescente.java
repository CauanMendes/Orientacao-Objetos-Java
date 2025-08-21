
package exercicios.lista2013.cap9.ex19;

public class LampadaIncandescente implements Lampada {
    private boolean ligada;

    @Override
    public void ligar() {
        ligada = true;
        System.out.println("Lampada Incandescente ligada.");
    }

    @Override
    public void desligar() {
        ligada = false;
        System.out.println("Lampada Incandescente desligada.");
    }

    @Override
    public boolean isLigada() {
        return ligada;
    }
    
}
