package OBJ2.aulas.generico;

import java.util.LinkedList;

public class Pilha <T> {
    private LinkedList<T> lista;

    public Pilha() {
        lista = new LinkedList<>();
    }
    
    public void adicionar(T valor){
        lista.addLast(valor);
    }
    
    public T remover(){
        if(lista.isEmpty() == false){
            T aux = lista.removeLast();
            return aux;
        }else{
            throw new RuntimeException("A pilha está vazia");
        }
        
    }
    
    @Override
    public String toString(){
        return lista.toString();
    }
    
    
}
