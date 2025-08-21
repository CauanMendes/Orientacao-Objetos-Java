package exercicios.lista2013.cap2.ex9;

public class Lampada {
    
    private boolean estadoDaLampada;
    private int watts;

    public Lampada(int w) {
        watts = w;
    }
    
    public int getWatts() {
        return watts;
    }
    
    public void setWatts(int w) {
        if( w > 0 )
            watts = w;
    }
    
    public boolean eEconomica() {
//        return watts <= 40;
        if( watts <= 40 ) {
            return true;
        } else {
            return false;
        }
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