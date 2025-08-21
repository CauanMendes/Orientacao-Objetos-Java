package aulas.classe.encapsulamento;

public class Pessoa {
    
    private double altura;
    private double pesoIdeal;
    private char sexo;

    public Pessoa(double a, char s) {
        altura = a;
        sexo = s;
        calcularPesoIdeal();
    }
    
    //Método Get
    public double getAltura(){
        return altura;
    }
    
    public char getSexo(){
        return sexo;
    }
    
    public double getPesoIdeal(){
        return pesoIdeal;
    }
    
    //Calcular PesoIdeal
    private void calcularPesoIdeal(){
        
        double resultado = 0.0;

        if(sexo == 'F' || sexo == 'f'){
            pesoIdeal = 62.1 * altura -  44.7;
        }
        else{
            if(sexo == 'M' || sexo == 'm'){

                pesoIdeal = 72.7 * altura - 58.0;

            }
        }
        setPesoIdeal(resultado);
        
    }
    
    // Método Set
    public void setAltura(double a){
        altura = a;
        calcularPesoIdeal();
    }
    
    public void setSexo(char s){
        sexo = s;
        calcularPesoIdeal();
    }
    
    private void setPesoIdeal(double p){
        if(p > 0){
            pesoIdeal = p;
        }
    }
}
