package OBJ2.exercicio.ex2;

import java.util.ArrayList;

public class NumeroDuplicado {
    private ArrayList lista;

    public NumeroDuplicado(ArrayList lista) {
       this.lista = lista;
    }
    
    public void verifDuplicados()throws Exception{
        for(int i = 0; i < lista.size(); i++){
            for(int j = i; j < lista.size(); i++){
                if(lista.get(j) == lista.get(i)){
                    throw new Exception("O número " + lista.get(j) +  " é repetido");
                }
                 
            }
        }
    }
    
    public static void main(String[] args) {
        
        ArrayList<Integer> lista = new ArrayList<>();
        
        lista.add(4);
        lista.add(3);
        lista.add(1);
        lista.add(4);
        
        NumeroDuplicado nd = new NumeroDuplicado(lista);
        try{
            nd.verifDuplicados();
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
        
    }
    
    
}
