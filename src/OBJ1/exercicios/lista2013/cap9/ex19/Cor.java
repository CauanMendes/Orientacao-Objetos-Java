
package exercicios.lista2013.cap9.ex19;

public class Cor {
    public static final Cor VERMELHO = new Cor("Vermelho");
    public static final Cor VERDE = new Cor("Verde");
    public static final Cor AZUL = new Cor("Azul");
    public static final Cor AMARELO = new Cor("Amarelo");
    public static final Cor BRANCO = new Cor("Branco");
    public static final Cor ROSA = new Cor("Rosa");
    public static final Cor LARANJA = new Cor("Laranja");

    private final String nome;

    private Cor(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return nome;
    }
}
