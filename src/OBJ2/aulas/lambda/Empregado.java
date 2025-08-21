
package OBJ2.aulas.lambda;

public class Empregado implements Comparable<Empregado>{
    private String nome;
    private String Departamento;
    private double salario;

    public Empregado(String nome, String Departamento, double salario) {
        setNome(nome);
        setDepartamento(Departamento);
        setSalario(salario);
    }
    
    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome != null){
            this.nome = nome;
        }else{
            throw new IllegalArgumentException("O nome não pode ser null");
        }
        
    }

    public String getDepartamento() {
        
        return Departamento;
    }

    public void setDepartamento(String Departamento) {
        
        if(Departamento != null){
            this.Departamento = Departamento;
        }else{
            throw new IllegalArgumentException("O departamento não pode ser null");
        }
        
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if(salario > 0){
            this.salario = salario;
        }else{
            throw new IllegalArgumentException("O Salário deve ser maior que 0");
        }
        
    }

    @Override
    public int compareTo(Empregado t) {
        
        if(getSalario() == t.getSalario()){
            return 0;
        }
        else{
            if(getSalario() > t.getSalario()){
                return 1;
            }else{
                return -1;
            }
        }
    }
    
    
    
    
    @Override
    public String toString() {
        return getNome() + "( " + getDepartamento() +", " + getSalario() + " )";
    }
    
    
    
    
}
