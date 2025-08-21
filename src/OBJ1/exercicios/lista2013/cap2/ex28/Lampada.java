package exercicios.lista2013.cap2.ex28;

import exercicios.lista2013.cap2.ex23.Contador;

public class Lampada {
    
    private boolean estadoDaLampada;
    private int watts;
    private Contador conta;

    public Lampada(int w) {
        setWatts(w);
        conta = new Contador();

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
        if(estadoDaLampada == false){
            estadoDaLampada = true;
            conta.incremento();
        }
    }
    
    public void apaga() {
        estadoDaLampada = false;
        
    }
    
    public void vezesAcesa(){
        conta.imprimir();
    }
    
    public void mostraEstado() {
        if( estadoDaLampada == true ) {
            System.out.println("A lâmpada está acesa.");
        } else {
            System.out.println("A lâmpada está apagada.");
        }
    }
    
}