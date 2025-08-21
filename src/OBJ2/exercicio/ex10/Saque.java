
package OBJ2.exercicio.ex10;

class Saque implements Runnable {
    private Conta conta;

    public Saque(Conta conta) {
        this.conta = conta;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            conta.sacar(70);
            try {
                Thread.sleep(60); // Simula tempo de processamento
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}