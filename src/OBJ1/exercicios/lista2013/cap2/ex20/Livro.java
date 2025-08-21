package exercicios.lista2013.cap2.ex20;

public class Livro {
    
    private String titulo;
    private String genero;
    private int anoPubli;
    private String autor;
    private double valor;
    
    public Livro(String titulo, String genero, int anoPubli, String autor, double valor) {
        this.titulo = titulo;
        this.genero = genero;
        this.anoPubli = anoPubli;
        this.autor = autor;
        this.valor = valor;
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnoPubli() {
        return anoPubli;
    }

    public void setAnoPubli(int anoPubli) {
        this.anoPubli = anoPubli;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    // Método para exibir informações do livro
    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Gênero: " + genero);
        System.out.println("Ano de Publicação: " + anoPubli);
        System.out.println("Autor: " + autor);
        System.out.println("Valor: R$" + valor);
    }
    
}
