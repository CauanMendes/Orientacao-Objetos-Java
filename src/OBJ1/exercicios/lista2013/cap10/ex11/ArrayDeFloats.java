package exercicios.lista2013.cap10.ex11;

public class ArrayDeFloats {
    
    private float[] array;

    public ArrayDeFloats(int tamanho, float valor) {
        array = new float[tamanho];
        preencherArray(valor);
    }
    
    private void preencherArray(float valor){
        for (int i = 0; i < array.length; i++) {
            array[i] = valor;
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
