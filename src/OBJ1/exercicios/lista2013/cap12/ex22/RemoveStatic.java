package exercicios.lista2013.cap12.ex22;

import java.util.ArrayList;

public class RemoveStatic {
    public static ArrayList<String> removeDuplicate(ArrayList<String> lista) {
        ArrayList<String> SemRepetidos = new ArrayList<>();
        for (String item : lista) {
            if (!SemRepetidos.contains(item)) {
                SemRepetidos.add(item);
            }
        }
        lista.clear();
        lista.addAll(SemRepetidos);  
        return lista;
    }
}
