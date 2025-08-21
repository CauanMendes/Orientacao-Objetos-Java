package exercicios.lista2013.cap4.ex2;

public class Lampada {
    private boolean estado;

    public Lampada(boolean estado) {
        setEstado(estado);
    }

    public boolean isEstado() {
        return estado;
    }

    private void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    public void acenderLampada(){
        setEstado(true);
    }
    public void apagarLampada(){
        setEstado(false);
    }
    
    public void mostrarEstado(){
       System.out.println(isEstado() ? "Está Acesa" : "Está Apagada");
    }
    
}
