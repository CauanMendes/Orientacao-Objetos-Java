
package exercicios.lista2013.cap9.ex19;

public class LampadaDeNatal implements Lampada{
    private boolean ligada;
    private Cor cor;

    public LampadaDeNatal(Cor cor) {
        setCor(cor);
    }

    @Override
    public void ligar() {
        ligada = true;
        System.out.println("Lampada de Natal " + cor + " ligada.");
    }

    @Override
    public void desligar() {
        ligada = false;
        System.out.println("Lampada de Natal " + cor + " desligada.");
    }

    @Override
    public boolean isLigada() {
        return ligada;
    }

    public Cor getCor() {
        return cor;
    }

    public void setCor(Cor cor) {
        this.cor = cor;
    }
}
