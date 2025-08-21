package OBJ2.simulado2;

public class Video {
    
    private String titulo;
    private int classificacao;
    private Genero genero;

    public Video(String titulo, int classificacao, Genero genero) {
        setTitulo(titulo);
        setClassificacao(classificacao);
        setGenero(genero);
    }

    public String getTitulo() {
        return titulo;
    }

    private void setTitulo(String titulo) {
        if(titulo != null){
            this.titulo = titulo;
        }else{
            throw new ErroPassivo("O nome não pode ser Nulo");
        }
    }

    public int getClassificacao() {
        
        return classificacao;
    }

    private void setClassificacao(int classificacao) {
        if(classificacao >= 0){
            this.classificacao = classificacao;
        }else{
            throw new ErroPassivo("Classificação não pode ser negativo");
        }
        
    }

    public Genero getGenero() {
        return genero;
    }

    private void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Vídeo - " + "Título: " + titulo + ", Classificação: " + classificacao + ", Gênero: " + genero;
    }
    
    
    
    
}
