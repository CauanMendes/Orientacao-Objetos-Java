package OBJ2.simulado2;

public class Pessoa {
    private String cpf;
    private String nome;

    public Pessoa(String nome, String cpf) {
        setCpf(cpf);
        setNome(nome);
    }

    public String getCpf() {
        return cpf;
    }

    private void setCpf(String cpf) {
        if(cpf == null){
            throw new ErroPassivo("Cpf não pode ser nulo.");
        }
        if(!cpf.matches("[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}-[0-9]{2}")){
            throw new ErroPassivo("Cpf inválido.");
        }
        this.cpf = cpf;
        
    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        if(nome != null){
            this.nome = nome;
        }else{
            throw new ErroPassivo("O nome não pode ser Nulo");
        }
    }

    @Override
    public String toString() {
        return "Pessoa{" + "cpf=" + getCpf() + ", nome=" + getNome() + '}';
    }
    
    
    
    
    
}
