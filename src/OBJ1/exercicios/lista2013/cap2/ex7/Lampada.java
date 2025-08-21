package exercicios.lista2013.cap2.ex7;

public class Lampada {
    
    private boolean estadoDaLampada;
    
    public Lampada() {
        this.estadoDaLampada = false;
    }
    
    public void acende() {
        estadoDaLampada = true;
    }
    
    public void apaga() {
        estadoDaLampada = false;
    }
    
    public void mostraEstado() {
        if( estadoDaLampada == true ) {
            System.out.println("A lâmpada está acesa.");
        } else {
            System.out.println("A lâmpada está apagada.");
        }
    }
   
}