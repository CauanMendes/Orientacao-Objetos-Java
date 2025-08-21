package OBJ2.simulado2;

import java.util.Comparator;

public class DivulgaVideos {
    
    public static void main(String[] args) throws ErroCritico {
        
        Catalogo lista = new Catalogo();
        
        Video v1 = new Video("Gente grande Parte 1", 14, Genero.ENTRETENIMENTO);
        Video v2 = new Video("Como treinar seu Dragão", 0, Genero.ENTRETENIMENTO);
        Video v3 = new Video("Israel está em guerra com Irã", 18, Genero.NOTICIA);
        
        try{
            lista.adicionarVideo(v1);
        lista.adicionarVideo(v2);
        lista.adicionarVideo(v3);
        }catch(ErroCritico ex){
            ex.printStackTrace();
        }
        
        
        System.out.println("\nTodos os vídeos do catálogo ordenados por título");
        
        lista.getVideos()
                .sorted(Comparator.comparing((e) -> e.getTitulo()))
                .forEach((v) -> System.out.println(v));
        
        
        System.out.println("\nOs vídeos que são apenas para menores de idade");
        lista.getVideos()
                .filter((v) -> v.getClassificacao() < 18)
                .forEach((v) -> System.out.println(v));
        
        System.out.println("\nOs vídeos em que no titulo se encontre a palavra Parte 1");
        
        lista.getVideos()
                .filter((v) -> v.getTitulo().matches(".*Parte 1*."))
                .forEach((v) -> System.out.println(v));
        
        System.out.println("\nTodos os vídeos do catáĺogo ordenados por classificação");
        
        lista.getVideos()
                .sorted(Comparator.comparing((v) -> v.getClassificacao()))
                .forEach((v) -> System.out.println(v));
    }
    
    
    
}
