package exercicios.lista2013.cap4.ex3;


public class Lampada {
    private boolean estado;
    private double watts;

    public Lampada(double watts) {
        setWatts(watts);
    }
    
    public Lampada(){
        this(60);
    }

    public boolean isEstado() {
        return estado;
    }

    public double getWatts() {
        return watts;
    }

    public void setWatts(double watts) {
        this.watts = watts;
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
       System.out.println("Watts: "+ getWatts());
    }
    
}
