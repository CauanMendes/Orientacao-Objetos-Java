/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulas.heranca.vivo;

/**
 *
 * @author aluno
 */
public class Vegetal extends SerVivo{
    
    private String localizacao;

    public Vegetal(String localizacao) {
        super(false);
        setLocalizacao(localizacao);
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    
    
    @Override
    protected String definicao() {
        return "É um vegetal. " + super.definicao(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
    
}
