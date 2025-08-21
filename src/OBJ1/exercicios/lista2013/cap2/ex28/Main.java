package exercicios.lista2013.cap2.ex28;

public class Main {
    
    public static void main(String[] args) {
        
        Lampada lamp = new Lampada(20);
        
        lamp.mostraEstado();
        
        lamp.acende();
        
        lamp.mostraEstado();
        
        lamp.apaga();
        
        lamp.acende();
        lamp.apaga();
        
        lamp.acende();
        lamp.apaga();
        
        lamp.mostraEstado();
        
        System.out.println( "Lampada é enconômica " + lamp.eEconomica() );
        
        lamp.vezesAcesa();
    }
}