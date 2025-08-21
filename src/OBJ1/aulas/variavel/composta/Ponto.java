/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulas.variavel.composta;

/**
 *
 * @author aluno
 */
public class Ponto {

    private double x, y;
    
    public Ponto(double x, double y) {
        setX(x);
        setY(y);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
    
   @Override
   public String toString(){
       return super.toString() + " (" + getX() + ", " + getY() + ")";
   }
    
}
