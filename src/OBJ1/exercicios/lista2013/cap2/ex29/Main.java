package exercicios.lista2013.cap2.ex29;

public class Main {
    public static void main(String[] args) {
        
        ContaBancariaSimplificada conta1 = new ContaBancariaSimplificada();
        
        conta1.abreConta("Cauan Mendes", 540.50, true);
        
        conta1.depositar(320);
        
        conta1.mostrarDados();
        
        conta1.sacar(1500);
        
        conta1.mostrarDados();
        
        ContaBancariaSimplificada conta2 = new ContaBancariaSimplificada();
        
        conta2.abreContaSimplificada("José Silva");
        
        conta2.depositar(129.49);
        
        conta2.mostrarDados();
        
    }
}
