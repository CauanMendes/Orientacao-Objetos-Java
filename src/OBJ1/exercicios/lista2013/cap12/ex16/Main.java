
package exercicios.lista2013.cap12.ex16;

import exercicios.lista2013.cap12.ex17.ListaDePalavras;

public class Main {
    public static void main(String[] args) {
        ListaDePalavras lp = new ListaDePalavras();
        
        lp.adicionar("Cauan");
        lp.adicionar("Cunha");
        lp.adicionar("Cunha");
        lp.adicionar("Mendes");
        
        lp.remover("Cunha");
        
        System.out.println(lp.contem("Mendes"));
        
        System.out.println(lp);
    }
}
