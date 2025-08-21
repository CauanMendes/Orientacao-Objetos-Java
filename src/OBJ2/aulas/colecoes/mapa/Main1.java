package OBJ2.aulas.colecoes.mapa;

import java.util.HashMap;
import java.util.Map;

public class Main1 {
    public static void main(String[] args) {
        Map<String, Double> notas = new HashMap<>();
        
        notas.put("João", 5.5);
        notas.put("Maria", 9.5);
        notas.put("Carlos", 1.5);
        
        System.out.println(notas.get("João"));
        
        for(String chave : notas.keySet()){
            double valor = notas.get(chave);
            System.out.println(chave + " : " + valor);
            
        }
        
        notas.put("João", 10.0);
        System.out.println(notas.get("João"));
    }
}
