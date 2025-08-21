
package exercicios.teixeira2012.cap6.ex1;

public class Triatleta extends Pessoa implements Ciclista, Nadador, Corredor {
    
    public Triatleta(String nome) {
        super(nome);
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo.");
    }

    @Override
    public void pedalar() {
        System.out.println(getNome() + " está pedalando.");
    }
}
