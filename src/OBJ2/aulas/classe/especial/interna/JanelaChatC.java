
package OBJ2.aulas.classe.especial.interna;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaChatC extends JanelaChat implements ActionListener{

    public JanelaChatC() {
        super();
        
        jButtonApagar.addActionListener(this);
        jButtonEnviar.addActionListener(this);
        
    }
    
    

    @Override
    public void actionPerformed(ActionEvent ae) {
        System.out.println(ae.getActionCommand());
        
        if(ae.getActionCommand().equals("Apagar")){
            System.out.println("ApagarMenssagem!");
            jTextAreaMensagem.setText("");
            jTextAreaMensagem.requestFocusInWindow();
        }else{
            if(ae.getActionCommand().equals("Enviar")){
                System.out.println("Enviar Mensagem!");

                String msg = jTextAreaMensagem.getText();

                if(msg.isEmpty() == false){
                    jTextAreaHistorico.append( msg + "\n");
                    jTextAreaMensagem.setText("");
                }
                jTextAreaMensagem.requestFocusInWindow();
            }
        }
    }
    
    
    
}
