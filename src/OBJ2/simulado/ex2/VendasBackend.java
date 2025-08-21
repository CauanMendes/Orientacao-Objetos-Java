package ex2;

public class VendasBackend{
    public static void main(String[] args) {
        Estoque biblioteca = new Estoque();
        
        Livro l1 = new Livro("Introdução Java", 2021, 159.30, Livro.LivroGenero.DIDATICO);
        Livro l2 = new Livro("Pedra filosofal", 2006, 125.30, Livro.LivroGenero.CONTO);
        Livro l3 = new Livro("Java avançado", 2023, 239.30, Livro.LivroGenero.DIDATICO);
        Livro l4 = new Livro("Rápido e devagar", 2010, 159.30, Livro.LivroGenero.AUTOAJUDA);
        
        biblioteca.adicionar(l1);
        
        biblioteca.adicionar(l2);
        biblioteca.adicionar(l2);
        biblioteca.adicionar(l2);
        biblioteca.adicionar(l2);
        biblioteca.adicionar(l2);
        biblioteca.adicionar(l2);
        biblioteca.remover(l2);
        
        biblioteca.adicionar(l3);
        biblioteca.adicionar(l3);
        biblioteca.adicionar(l3);
        biblioteca.adicionar(l3);
        biblioteca.remover(l3);
        
        
        biblioteca.adicionar(l4);
        biblioteca.adicionar(l4);
        biblioteca.adicionar(l4);
        
        Thread ponto1 = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Ponto 1 "+ biblioteca.remover(l1));
                System.out.println("Ponto 1 "+ biblioteca.remover(l2));
                System.out.println("Ponto 1 "+ biblioteca.remover(l3));

            }
        });
        
         Thread ponto2 = new Thread(() ->{
                 System.out.println("Ponto 2 "+ biblioteca.remover(l1));
                System.out.println("Ponto 2 "+ biblioteca.remover(l2));
                System.out.println("Ponto 2 "+ biblioteca.remover(l3));
         });
         Thread ponto3 = new Thread(() ->{
                 System.out.println("Ponto 3 "+ biblioteca.remover(l1));
                System.out.println("Ponto 3 "+ biblioteca.remover(l2));
                System.out.println("Ponto 3 "+ biblioteca.remover(l3));
         });
         
         ponto1.start();
         ponto2.start();
         ponto3.start();
    }
}
