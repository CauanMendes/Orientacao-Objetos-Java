/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulas.heranca.vivo;

/**
 *
 * @author aluno
 */
public class Animal extends SerVivo{
    public Animal(){
        super(true);
    }

    @Override
    protected String definicao() {
        return "É um animal.";
    }
    
    
    
}
