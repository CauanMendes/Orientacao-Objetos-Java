package OBJ2.simulado2;

import java.util.LinkedList;
import java.util.Queue;

public class FilaDeEspera {
    Queue<Pessoa> fila;

    public FilaDeEspera() {
        fila = new LinkedList<>();
    }
    
    public boolean adicionarPessoa(Pessoa p){
        if(fila.contains(p)){
            return false;
        }else{
            fila.offer(p);
            return true;
        }
    }
    
    public synchronized boolean removerPessoa(){
        if(fila.isEmpty()){
            return false;
        }else{
            fila.remove();
            return true;
        }
    }

    @Override
    public String toString() {
        return "FilaDeEspera{" + "fila=" + fila + '}';
    }
    
    
    
    
}
