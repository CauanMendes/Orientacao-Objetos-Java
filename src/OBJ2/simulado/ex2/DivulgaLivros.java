package ex2;

import ex2.Livro.LivroGenero;

public class DivulgaLivros {
    public static void main(String[] args) {
        
        Estoque biblioteca = new Estoque();
        
        Livro l1 = new Livro("Introdução Java", 2021, 159.30, LivroGenero.DIDATICO);
        Livro l2 = new Livro("Pedra filosofal", 2006, 125.30, LivroGenero.CONTO);
        Livro l3 = new Livro("Java avançado", 2023, 239.30, LivroGenero.DIDATICO);
        Livro l4 = new Livro("Rápido e devagar", 2010, 159.30, LivroGenero.AUTOAJUDA);
        
        biblioteca.adicionar(l1);
        biblioteca.adicionar(l1);
        
        biblioteca.adicionar(l2);
        biblioteca.remover(l2);
        
        biblioteca.adicionar(l3);
        biblioteca.adicionar(l3);
        biblioteca.remover(l3);
        
        
        biblioteca.adicionar(l4);
        biblioteca.adicionar(l4);
        biblioteca.adicionar(l4);
        
        String regex = ".*Java.*";
        
        
        
        biblioteca.getLivros().stream().sorted().forEach( lista -> System.out.println(lista));
        System.out.println("-------------------------------------");
        biblioteca.getLivros().stream().filter((l) -> l.getAno() >= 2021)
           .forEach( lista -> System.out.println(lista));
        System.out.println("-------------------------------------");
        biblioteca.getLivros().stream().filter((l) -> l.getNome().matches(regex))
           .forEach( lista -> System.out.println(lista));
        
        
    }
}
