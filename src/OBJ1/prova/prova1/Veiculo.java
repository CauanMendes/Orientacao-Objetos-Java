package aq3031713p1;

public class Veiculo {
    
    private String nome;
    private int ano;
    private String placa;
    private boolean pequeno;

    public Veiculo(String nome, int ano, String placa, boolean pequeno) {
        this.nome = nome;
        this.ano = ano;
        this.placa = placa;
        this.pequeno = pequeno;
    }

    public String getNome() {
        return nome;
    }

    public int getAno() {
        return ano;
    }

    public String getPlaca() {
        return placa;
    }

    public boolean isPequeno() {
        return pequeno;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    private void setAno(int ano) {
        this.ano = ano;
    }

    private void setPlaca(String placa) {
        this.placa = placa;
    }

    private void setPequeno(boolean pequeno) {
        this.pequeno = pequeno;
    }
    
    
    
    
}
