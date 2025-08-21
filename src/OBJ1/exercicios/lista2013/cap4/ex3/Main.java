package exercicios.lista2013.cap4.ex3;

public class Main {
        public static void main(String[] args) {
        Lampada lp = new Lampada();
        Lampada lp2 = new Lampada(105);
        
        lp2.mostrarEstado();
        
        lp.acenderLampada();
        
        lp.mostrarEstado();
    }
}
