
package exercicios.lista2013.cap12.ex27;

import java.util.ArrayList;

public class MaquinaDeKaraoke {
    
    private ArrayList<String> lista;
    
    public MaquinaDeKaraoke() {
        lista = new ArrayList();
    }
    
    public boolean addMusica(String musica){
        if (lista.contains(musica)) {
            return false;
        }else{
            lista.add(musica);
            return true;
        }
        
    }
    
    public boolean removeMuscia(String musica){
        if(lista.contains(musica)){
            lista.remove(musica);
            return true;
        }else{
            return false;
        }
    }
    
    public void antecipar(String musica){
        if(lista.contains(musica)){
            int index = lista.indexOf(musica);
            lista.remove(index);
            lista.add(index  - 1, musica);
        }
    }
    
    public void adiar(String musica){
        if(lista.contains(musica)){
            int index = lista.indexOf(musica);
            lista.remove(index);
            lista.add(index  + 1, musica);
        }
    }
    
    public void tocouMusica(){
        //lista.removeFirst();
    }

    @Override
    public String toString() {
        return "MaquinaDeKaraoke\n" + "lista Música:" + lista;
    }
    
    
}
