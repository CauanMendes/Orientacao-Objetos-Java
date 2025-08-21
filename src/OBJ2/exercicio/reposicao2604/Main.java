package OBJ2.exercicio.reposicao2604;

public class Main {
    public static void main(String[] args) {
        Buffer buffer = new Buffer(5); // Define capacidade do buffer

        Produtor produtor = new Produtor(buffer);
        Consumidor consumidor = new Consumidor(buffer);

        produtor.start();
        consumidor.start();
    }
}

