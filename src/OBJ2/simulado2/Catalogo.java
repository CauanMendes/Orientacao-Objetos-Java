
package OBJ2.simulado2;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Catalogo {
    
    private List<Video> lista;

    public Catalogo() {
        lista = new ArrayList<>();
    }
    
    public boolean adicionarVideo(Video video) throws ErroCritico{
        if(lista.contains(video)){
            throw new ErroCritico("O vídeo já está na lista");
        }else{
            lista.add(video);
        }
        return true;
    }
    
    public boolean removerVideo(Video video)throws ErroCritico{
        if(lista.contains(video)){
            lista.remove(video);
        }else{
            throw new ErroCritico("O vídeo não está na lista");
        }
        return true;
    }

    @Override
    public String toString() {
        return "Catalogo{" + "lista=" + lista + '}';
    }
    
    public Stream<Video> getVideos(){
        return lista.stream();
    }
    
    
}
