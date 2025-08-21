package exercicios.lista2013.cap2.ex23;

public class Contador {
    private int valor = 0;
    
    private void decremento(){
        valor--;
    }
    
    public void incremento(){
        valor++;
    }
    
    public void imprimir(){
        System.out.println("O contador está em "+ valor);
    }
    
    public void Zerar(){
        valor = 0;
    }
}
