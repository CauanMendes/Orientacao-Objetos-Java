package exercicios.lista2013.cap10.ex13;

public class Main {
    public static void main(String[] args) {
        ArrayDeFloats ar1 = new ArrayDeFloats(4);
        ArrayDeFloats ar2 = new ArrayDeFloats(2);
        ArrayDeFloats ar3 = new ArrayDeFloats(2);
        
        System.out.println("ar2.eIgual(ar3): " + ar2.eIgual(ar3));
        System.out.println("ar2.eIgual(ar1): " + ar2.eIgual(ar1));
        
        ar3.setNumArray(0, 4);
        
        System.out.println("ar2.eIgual(ar3): " + ar2.eIgual(ar3));
    }
}
