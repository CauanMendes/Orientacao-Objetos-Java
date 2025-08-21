/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulas.heranca.vivo;

/**
 *
 * @author aluno
 */
public class SerVivo {
    private boolean move;
    
    public SerVivo(boolean move){
        setMove(move);
    }

    public boolean isMove() {
        return move;
    }

    public void setMove(boolean move) {
        this.move = move;
    }
    
    protected String definicao(){
        return isMove() ? "É um ser vivo que se move" : "É um ser vivo que não se move";
    }

    @Override
    public String toString() {
        return definicao();
    }
    
    
}
