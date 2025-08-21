
package OBJ2.exercicio.ex10;

class Conta {
    private int saldo = 0;

    public synchronized void depositar(int valor) {
        saldo += valor;
        System.out.println(Thread.currentThread().getName() + " depositou R$" + valor + " | Saldo atual: R$" + saldo);
    }

    public synchronized void sacar(int valor) {
        if (saldo >= valor) {
            saldo -= valor;
            System.out.println(Thread.currentThread().getName() + " sacou R$" + valor + " | Saldo atual: R$" + saldo);
        } else {
            System.out.println(Thread.currentThread().getName() + " tentou sacar R$" + valor + " | Saldo insuficiente: R$" + saldo);
        }
    }

    public int getSaldo() {
        return saldo;
    }
}