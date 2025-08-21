package aulas.colecoes.arraylist;
import java.util.ArrayList;
import aulas.variavel.composta.Ponto;

public class Main {
    public static void main(String[] args) {
        ArrayList lista = new ArrayList(); // está implicito o uso do genérico Object (Linha 9)
        
        lista.add(13);
        lista.add(3);
        lista.add(1);
        lista.add(2);
        lista.add(-1);

        System.out.println(lista.get(2));
        System.out.println(lista.contains(2));
        System.out.println(lista.contains(51));
        System.out.println(lista.size());
        
        System.out.println("===============");
        
        for(int i = 0; i < lista.size(); i++){
            System.out.println(lista.get(i));
        }
        
        lista.set(1, 1951);
        lista.remove(0); //remove o elemento do indice 0
        
        lista.remove(lista.indexOf(-1)); // remove o elemento -1
        
        System.out.println("===============");
        
        for(int i = 0; i < lista.size(); i++){
            System.out.println(lista.get(i));
        }
        
        ArrayList<Ponto> pontos = new ArrayList<>();
        
        pontos.add(new Ponto(5.0, 12.0));
        
        System.out.println(pontos.get(0));
        

    }
}
