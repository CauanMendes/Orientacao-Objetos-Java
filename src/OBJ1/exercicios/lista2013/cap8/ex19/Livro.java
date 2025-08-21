package exercicios.lista2013.cap8.ex19;

public class Livro {
    
    private String titulo;
    private String genero;
    private int anoPubli;
    private String autor;
    
    public Livro(String titulo, String genero, int anoPubli, String autor) {
        this.titulo = titulo;
        this.genero = genero;
        this.anoPubli = anoPubli;
        this.autor = autor;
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


    // Método para exibir informações do livro
    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Gênero: " + genero);
        System.out.println("Ano de Publicação: " + anoPubli);
        System.out.println("Autor: " + autor);
    }
    
}