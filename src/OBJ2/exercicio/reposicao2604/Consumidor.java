package OBJ2.exercicio.reposicao2604;


public class Consumidor extends Thread {
    private final Buffer buffer;

    public Consumidor(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (true) {
                buffer.consumir();
                Thread.sleep(1000); // simula tempo de consumo
            }
        } catch (InterruptedException e) {
            System.out.println("Consumidor interrompido.");
        }
    }
}
