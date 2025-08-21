
package exercicios.lista2013.cap10.ex13;
import java.util.Arrays;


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
    
    public void setNumArray(int index, float valor){
        array[index] = valor;
    }
    
    public boolean eIgual(ArrayDeFloats arraysecond){
        if(array.length != arraysecond.array.length){
            return false;
        }
        for(int i = 0; i < array.length; i++ ){
            if(array[i] != arraysecond.array[i]){
                return false;
            }
        }
        return true;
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
