
package OBJ2.exercicio.ex10;

public class Main {
     public static void main(String[] args) {
        Conta conta = new Conta();

        Thread t1 = new Thread(new Deposito(conta), "Thread-Deposito");
        Thread t2 = new Thread(new Saque(conta), "Thread-Saque");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Saldo final: R$" + conta.getSaldo());
    }
}
