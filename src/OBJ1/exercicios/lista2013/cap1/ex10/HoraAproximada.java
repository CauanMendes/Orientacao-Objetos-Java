package exercicios.lista2013.cap1.ex10;

public class HoraAproximada {

    private int hora;
    private int minuto;

    public HoraAproximada(int h, int m) {        
        if( horaEValida(h, m) == true ) {
            hora = h;
            minuto = m;
        }
    }
    
    public int getHora() {
        return hora;
    }
    
    public int getMinuto() {
        return minuto;
    }
    
    public void setHora(int h) {
        if( h >= 0 && h <= 23 )
            hora = h;
    }
    
    public void setMinuto(int m) {
        if( m >= 0 && m <= 59 )
            minuto = m;
    }
    
    private boolean horaEValida(int h, int m) {
        if( ( h >= 0 && h <= 23 )
                && ( m >= 0 && m <= 59 ) ) {
            return true;
        } else {
            return false;
        }
    }
    
}