package OBJ2.simulado2;

public class ErroCritico extends Exception{
    private String mensagem;

    public ErroCritico(String mensagem) {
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
        return "ErroCritico{" + "mensagem=" + getMensagem() + '}';
    }
    
    
}
