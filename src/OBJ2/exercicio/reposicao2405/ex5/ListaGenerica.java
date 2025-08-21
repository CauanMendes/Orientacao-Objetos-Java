
package OBJ2.exercicio.reposicao2405.ex5;

import java.util.ArrayList;
import java.util.List;

public class ListaGenerica {
    public static <T> List unirVetor(List<T> lista1, List<T> lista2){
        List<T> listaUnificada = new ArrayList<>();
            
        int tamanho = lista1.size() + lista2.size();
        
        for (int i = 0; i < tamanho; i++) {
            if (i < lista1.size()) {
                listaUnificada.add(lista1.get(i));
            }
            if (i < lista2.size()) {
                listaUnificada.add(lista2.get(i));
            }
        }

        return listaUnificada;
            
    }
    
    public static void main(String[] args) {
        List<String> lista1 = new ArrayList<>();
        lista1.add("A");
        lista1.add("C");
        lista1.add("E");
        
        List<String> lista2 = new ArrayList<>();
        lista2.add("B");
        lista2.add("D");
        lista2.add("F");
        
        List<String> mescla = unirVetor(lista1, lista2);
        
        System.out.println(mescla);
    }
}
