
package exercicios.teixeira2012.cap6.ex2;

public class Main {
    public static void main(String[] args) {
        Poupanca p = new Poupanca("Felipe");
        
        p.depositar(500.0);
        
        p.reajustar(10);
        
        System.out.println(p.getSaldo());
    }
}
