package ex1;

public class ErroSimples extends RuntimeException{
    
    private String mensagem;
    
    public ErroSimples(String mensagem){
        super(mensagem);
        this.mensagem = mensagem;
    }

    public String getMensagem() {
        return mensagem;
    }

    @Override
    public String toString() {
        return "ErroSimples{" + "mensagem=" + getMensagem() + '}';
    }
    
    
}
