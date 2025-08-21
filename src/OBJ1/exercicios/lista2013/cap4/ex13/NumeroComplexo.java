package exercicios.lista2013.cap4.ex13;

public class NumeroComplexo {
    private double real;
    private double imaginario;
    
    public NumeroComplexo(double real, double imaginario){
        setReal(real);
        setImaginario(imaginario);
    }
    
    public NumeroComplexo(double real){
        this(real, 0.0);
    }
    public NumeroComplexo(){
        this(0.0, 0.0);
    }

    public void setReal(double real) {
        this.real = real;
    }

    public void setImaginario(double imaginario) {
        this.imaginario = imaginario;
    }

    public double getReal() {
        return real;
    }

    public double getImaginario() {
        return imaginario;
    }
    
    public void imprimirNumero(){
        System.out.println(getReal() + " + " + getImaginario() + "i");
    }
    
    public boolean eIgual(double real, double imaginario){
        if(this.real == real && this.imaginario == imaginario){
            return true;
        }else{
            return false;
        }
    }
    
    public void soma(double real, double imaginario){
        double somareal = this.real + real;
        double somaimaginario = this.imaginario + imaginario;
        if(somaimaginario > 0){
            System.out.println(somareal+ " + " + somaimaginario + "i");
        }
        else{
            System.out.println(somareal+ " " + somaimaginario + "i");
        }
        
    }
    public void subtracao(double real, double imaginario){
        double somareal = this.real - real;
        double somaimaginario = this.imaginario - imaginario;
        if(somaimaginario > 0){
            System.out.println(somareal+ " + " + somaimaginario + "i");
        }
        else{
            System.out.println(somareal+ " " + somaimaginario + "i");
        }
    }
    
    public void multiplicacao(double real, double imaginario){
        double somareal = (this.real * real) + ((this.imaginario * imaginario) * -1);
        double somaimaginario = (this.imaginario * real) + (this.real * (-imaginario));
        
        if(somaimaginario > 0){
            System.out.println(somareal+ " + " + somaimaginario + "i");
        }
        else{
            System.out.println(somareal+ " " + somaimaginario + "i");
        }
    }
    
    public void divisao(double real, double imaginario){
        double dividendoreal = (this.real * real) + ((this.imaginario * (-imaginario)) * -1);
        double dividendoimaginario = (this.imaginario * real) + (this.real * (-imaginario));
        double divisorreal = (real * real) + ((imaginario * (-imaginario)) * -1);
        double divisorimaginario = (imaginario * real) + (real * (-imaginario));
        
        if(dividendoimaginario > 0){
            System.out.println(dividendoreal + " / " + divisorreal + " + "  + dividendoimaginario+"i" + " / " + divisorreal);
        }
        else{
            System.out.println(dividendoreal + " / " + divisorreal + " "  + dividendoimaginario+"i" + " / " + divisorreal);
        }
        
        
        
    }
    
}
