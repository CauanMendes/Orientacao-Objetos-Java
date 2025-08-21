package OBJ2.simulado2;

public class ErroPassivo extends RuntimeException {
    private String mensagem;

    public ErroPassivo(String mensagem) {
        super(mensagem);
        setMensagem(mensagem);
    }
    
    public String getMensagem() {
        return mensagem;
    }

    private void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public String toString() {
        return "ErroPassivo{" + "mensagem=" + getMensagem() + '}';
    }
    
    
    
}
