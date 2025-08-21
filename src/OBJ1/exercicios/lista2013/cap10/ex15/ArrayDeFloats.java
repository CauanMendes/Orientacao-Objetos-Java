
package exercicios.lista2013.cap10.ex15;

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
    
    public float somaArray(){
        float soma = 0.0f;
        for(int i = 0; i < array.length; i++){
            soma += array[i];
        }
        return soma;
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
