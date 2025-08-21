package exercicios.lista2013.cap8.ex19;

public class LivroLivraria extends Livro{
    
    private int estoque;
    private double valor;

    public LivroLivraria(String titulo, String genero, int anoPubli, String autor, double valor, int estoque) {
        super(titulo, genero, anoPubli, autor);
        setEstoque(estoque);
        setValor(valor);
    }

    public int getEstoque() {
        return estoque;
    }

    public double getValor() {
        return valor;
    }

    private void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    private void setValor(double valor) {
        this.valor = valor;
    }

    
    
}
