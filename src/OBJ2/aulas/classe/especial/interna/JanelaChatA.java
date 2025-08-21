package OBJ2.aulas.classe.especial.interna;

public class JanelaChatA extends JanelaChat{


    public JanelaChatA(){
        super(); // criação da janela
        
        jButtonApagar.addActionListener(new ApagarMensagem(jTextAreaMensagem));
        jButtonEnviar.addActionListener(new EnviarMensagem(jTextAreaMensagem, jTextAreaHistorico));
    }
    
}
