package aulas.classe.basic;

public class Pessoa {
    
    //atributos
    public double altura;
    public double pesoIdeal;
    public char sexo;
    
    // construtor
    public Pessoa(double a, char s){
        altura = a;
        sexo = s;
        calcularPesoIdeal();
    }
    
    
    //métodos (operações)
    
    public void calcularPesoIdeal(){
        
        if(sexo == 'F' || sexo == 'f'){
            pesoIdeal = 62.1 * altura -  44.7;
        }
        else{
            if(sexo == 'M' || sexo == 'm'){
                
                pesoIdeal = 72.7 * altura - 58.0;
        
            }
        }
        
    }
}
    
    