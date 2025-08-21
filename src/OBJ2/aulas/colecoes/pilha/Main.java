package OBJ2.aulas.colecoes.pilha;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<String> pilha = new Stack<>();
        
        pilha.push("azul");
        pilha.push("roxo");
        pilha.push("verde");
        
        while(pilha.empty() == false){
            // LIFO - o último a entrar é o primeiro a sair
            System.out.println(pilha.pop());
        }
    }
}
