package OBJ2.exercicio.reposicao2405.ex6;

import java.util.ArrayList;
import java.util.List;

public class CompararLista {
    public static <T extends Comparable<T>> List<T> maiorQue(List<T> lista, T valor){
        
        List<T> listaMaior = new ArrayList<>(); 
        
        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i).compareTo(valor) >= 0){
                listaMaior.add(lista.get(i));
            }
        }
        return listaMaior;
    }
    
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>();
        lista.add(5);
        lista.add(3);
        lista.add(6);
        lista.add(8);
        
        System.out.println(maiorQue(lista, 5));
        
        
        List<String> listastr = new ArrayList<>();
        listastr.add("HAEG");
        listastr.add("B");
        listastr.add("Z");
        listastr.add("E");
        
        System.out.println(maiorQue(listastr, "D"));
    }
}
