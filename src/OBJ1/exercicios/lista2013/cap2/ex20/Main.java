package exercicios.lista2013.cap2.ex20;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Casa branca", "Ficção", 2008, "Pedro Carvalho", 48.5);
        
        livro1.exibirInformacoes();
        
        livro1.setValor(42.25);
        
        System.out.println("Promoção");
        
        livro1.exibirInformacoes();
    }
}
