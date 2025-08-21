package OBJ2.exercicio.reposicao2604;

import java.util.ArrayList;
import java.util.List;

public class Buffer {
    private final List<Integer> buffer;
    private final int capacidade;

    public Buffer(int capacidade) {
        this.capacidade = capacidade;
        this.buffer = new ArrayList<>();
    }

    // Método para o produtor adicionar um item ao buffer
    public synchronized void produzir(int item) throws InterruptedException {
        while (buffer.size() == capacidade) {
            System.out.println("Buffer cheio. Produtor aguardando...");
            wait(); // espera até que haja espaço
        }
        buffer.add(item);
        System.out.println("Produtor adicionou: " + item);
        notifyAll(); // notifica o consumidor
    }

    // Método para o consumidor remover um item do buffer
    public synchronized int consumir() throws InterruptedException {
        while (buffer.isEmpty()) {
            System.out.println("Buffer vazio. Consumidor aguardando...");
            wait(); // espera até que haja item
        }
        int item = buffer.remove(0);
        System.out.println("Consumidor removeu: " + item);
        notifyAll(); // notifica o produtor
        return item;
    }
}
