
package exercicios.lista2013.cap10.ex14;

import exercicios.lista2013.cap10.ex15.*;

public class ArrayDeFloats {
    private float[] array;

    public ArrayDeFloats(int tamanho) {
        array = new float[tamanho];
        preencherArray();   
    }
    
    private void preencherArray(){
        for (int i = 0; i < array.length; i++) {
            array[i] = i;
        }
    }
    
    public void somaElemArray(float valor){
        for(int i = 0; i < array.length; i++){
            array[i] += valor;
        }
    }

    @Override
    public String toString() {
        String resp = "";
        for (int i = 0; i < array.length; i++) {
            resp += array[i] + "\t";
        }
        return resp;
    }
    
    
}
