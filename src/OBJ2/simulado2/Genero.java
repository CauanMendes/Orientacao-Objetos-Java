package OBJ2.simulado2;

public enum Genero {
    
    ENTRETENIMENTO("ENTRETENIMENTO"),
    EDUCACAO("EDUCACAO"),
    NOTICIA("NOTICIA");
    
    private String nome;

    private Genero(String nome) {
        setNome(nome);
    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        if(nome.matches("[A-Z]+")){
            this.nome = nome;
        }
        else{
            throw new ErroPassivo("Apenas Letras Maiusculas");
        }
    }

    @Override
    public String toString() {
        return getNome();
    }
    
    
}
