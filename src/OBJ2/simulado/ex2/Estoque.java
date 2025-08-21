package ex2;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Estoque {
    Map<Livro, Integer> prateleira = new HashMap<>();
    
    public synchronized boolean adicionar(Livro livro){
        if(prateleira.containsKey(livro) == true){
            prateleira.put(livro, prateleira.get(livro) + 1);
        }else{
            prateleira.put(livro, 1);
        }
        return true;
    }
    
    public synchronized boolean remover(Livro livro){
        if(prateleira.containsKey(livro) == true){
            if(prateleira.get(livro) > 0){
                prateleira.put(livro, prateleira.get(livro) - 1);
                return true;
            } 
        }
        return false;
    }

    @Override
    public String toString() {
        return prateleira.toString();
    }
    
    public Set<Livro> getLivros(){
        return prateleira.keySet();
    }
    
    
    
    
}
