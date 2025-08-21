
package exercicios.lista2013.cap12.ex16;

import java.util.ArrayList;

import java.util.ArrayList;

public class ListaDePalavras {
    private ArrayList<String> lista;

    public ListaDePalavras() {
        lista = new ArrayList<>();
    }

    public void adicionar(String palavra) {
        lista.add(palavra);
    }

    public boolean remover(String palavra) {
        return lista.remove(palavra);
    }

    public boolean contem(String palavra) {
        return lista.contains(palavra);
    }

    @Override
    public String toString() {
        StringBuilder resultado = new StringBuilder();

        for (String str : lista) {
            resultado.append(str).append(" ");
        }

        return resultado.toString().trim();
    }

    public int tamanho() {
        return lista.size();
    }
}

