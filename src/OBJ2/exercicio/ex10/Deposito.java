
package OBJ2.exercicio.ex10;

class Deposito implements Runnable {
    private Conta conta;

    public Deposito(Conta conta) {
        this.conta = conta;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            conta.depositar(100);
            try {
                Thread.sleep(50); // Simula tempo de processamento
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}