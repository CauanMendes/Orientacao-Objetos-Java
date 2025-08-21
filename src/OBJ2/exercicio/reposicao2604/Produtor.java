
package OBJ2.exercicio.reposicao2604;



public class Produtor extends Thread {
    private final Buffer buffer;

    public Produtor(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        int valor = 0;
        try {
            while (true) {
                buffer.produzir(valor++);
                Thread.sleep(500); // simula tempo de produção
            }
        } catch (InterruptedException e) {
            System.out.println("Produtor interrompido.");
        }
    }
}
