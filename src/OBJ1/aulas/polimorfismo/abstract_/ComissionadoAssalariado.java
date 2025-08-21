
package aulas.polimorfismo.abstract_;

public class ComissionadoAssalariado extends Comissionado{
    
    private double salario;

    public ComissionadoAssalariado(String nome, String cpf, double valorVendas, double porcentagem, double salario) {
        super(nome, cpf, valorVendas, porcentagem);
        setSalario(salario);
    }
    
    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    protected double proventoSemanal() {
        return super.proventoSemanal() + (salario / 4.0);
    }
    
    
    
}
