package aq3031713p1;

public class Pessoa {
    private String nome;
    private int idade;
    private double peso;
    private double altura;
    private double imc;

    public Pessoa(String nome, int idade, double peso, double altura) {
        this.nome = nome;
        setPeso(peso);
        setAltura(altura);
        setIdade(idade);
    }

    private void calcularImc(){
        imc = peso / (altura * altura);
    }
    
    public void imprimirPessoa(){
        System.out.println("=-=-=--=-=-=-=-=-=");
        System.out.println("Nome: "+ nome);
        System.out.println("Idade: "+ idade);
        System.out.println("Peso: "+ peso);
        System.out.println("Altura: "+ altura);
        System.out.printf("IMC: %.2f\n", imc);
        System.out.println("=-=-=--=-=-=-=-=-=");
    }
    
    public void imprimirStatus(){
        
        if(imc <= 18.4){
            System.out.println("Abaixo do Peso(IMC até 18,4)");
        }
        else if(imc <= 24.9){
            System.out.println("Peso Ideal(IMC de 18,5 a 24,9)");
        }
        else if(imc <= 29.9){
            System.out.println("Sobrepeso(IMC de 25 a 29,9)");
        }
        else{
            System.out.println("Obesidade(IMC de 30 em diante)");
        }
        
    }
    

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    public double getImc() {
        return imc;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        if(idade > 0){
            this.idade = idade;
        }
        
    }

    public void setPeso(double peso) {
        if(peso > 0){
            this.peso = peso;
            if(altura > 0){
                calcularImc();
            }
        }
        
    }

    public void setAltura(double altura) {
        if(altura > 0){
            this.altura = altura;
            if(peso > 0){
                calcularImc();
            }
            
        }
        
    }

    private void setImc(double imc) {
        this.imc = imc;
    }
    
    public boolean EMaisVelho(Pessoa p){
        return idade > p.getIdade();
    }
    
}

