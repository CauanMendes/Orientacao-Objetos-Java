package aulas.polimorfismo.interface_;

public class Assalariado extends Empregado{
    
    private double salario;

    public Assalariado( String nome, String cpf, double salario) {
        super(nome, cpf);
        setSalario(salario);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if(salario > 0){
            this.salario = salario;
        }
        
    }

    @Override
    protected double proventoSemanal() {
        return getSalario() / 4.0;
    }
    
    @Override
    public double getValor(){
        return proventoSemanal();
    }
    
}
