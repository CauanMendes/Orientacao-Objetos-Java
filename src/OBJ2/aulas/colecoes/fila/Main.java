package OBJ2.aulas.colecoes.fila;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();
        
        fila.offer("azul");
        fila.offer("roxo");
        fila.offer("verde");
        
        while(fila.isEmpty() == false){
            //Fifo - Quem entra primeiro sai primeiro
            System.out.println(fila.poll());
        }
    }
}
