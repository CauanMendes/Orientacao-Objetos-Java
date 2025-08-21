package exercicios.lista2013.cap10.ex17;

public class Main {
    public static void main(String[] args) {
        ArrayDeFloats ar = new ArrayDeFloats(8);
        
        
        System.out.println(ar.toString());
        
        
        System.out.println(ar.existe(5));
        
        ar.setNumArray(0, 15);
        
        System.out.println(ar.existe(15));
        
        
        
    }
}
