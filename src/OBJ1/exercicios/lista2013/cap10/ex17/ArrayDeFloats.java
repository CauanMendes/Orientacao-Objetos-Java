package exercicios.lista2013.cap10.ex17;

public class ArrayDeFloats {
    
    private float[] array;

    public ArrayDeFloats(int espacos) {
        array = new float[espacos];
        preencherArray();
    }
    
    private void preencherArray(){
        for(int i = 0; i < array.length; i++){
            array[i] = i;
        }
    }

    @Override
    public String toString() {
        String resp = "";
        for(int i = 0; i < array.length; i++){
            resp += array[i] + "\t";
        }
        return resp;
    }
    
    
    public boolean existe(int v){
        for(int i = 0; i < array.length; i++){
            if(array[i] == v){
                return true;
            }
        }
        return false;
    }

    private void setArray(float[] array) {
        this.array = array;
    }
    
    public void setNumArray(int i, float n){
        array[i] = n;
    }
    
}