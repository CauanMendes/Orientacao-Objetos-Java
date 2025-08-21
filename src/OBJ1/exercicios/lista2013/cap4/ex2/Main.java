package exercicios.lista2013.cap4.ex2;

public class Main {
    public static void main(String[] args) {
        Lampada lp = new Lampada(true);
        
        lp.mostrarEstado();
        
        lp.apagarLampada();
        
        lp.mostrarEstado();
    }
}
