
package exercicios.lista2013.cap12.ex17;

import java.util.ArrayList;

public class ListaDePalavras {
    private ArrayList<String> lista;
    

    public ListaDePalavras() {
        lista = new ArrayList<>();
    }

    public ArrayList<String> getLista() {
        return lista;
    }

    public void setLista(ArrayList<String> lista) {
        this.lista = lista;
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
    
    public int conta(String palavra) {
        int contador = 0;
        for (String str : lista) {
            if (str.equals(palavra)) {
                contador++;
            }
        }
        return contador;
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

