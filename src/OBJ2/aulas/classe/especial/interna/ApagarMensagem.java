
package OBJ2.aulas.classe.especial.interna;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;// é uma interface funcional ou seja dispoẽ de somente um método sendo este actionPerformed
import javax.swing.JTextArea;

public class ApagarMensagem implements ActionListener{
    
    private JTextArea jTextAreaMensagem;

    public ApagarMensagem(JTextArea jTextAreaMensagem) {
        this.jTextAreaMensagem = jTextAreaMensagem;
        
    }
    
    @Override
    public void actionPerformed(ActionEvent ae){
        System.out.println("ApagarMenssagem!");
        jTextAreaMensagem.setText("");
        jTextAreaMensagem.requestFocusInWindow();
    }
}
