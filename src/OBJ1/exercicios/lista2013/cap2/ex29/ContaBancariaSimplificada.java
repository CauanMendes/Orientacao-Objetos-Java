package exercicios.lista2013.cap2.ex29;


public class ContaBancariaSimplificada {
    
    private String nomeCorretista;
    private double saldo;
    private boolean contaEspecial;
    
    public void abreConta(String nome, double valor, boolean especial){
        nomeCorretista = nome;
        saldo = valor;
        contaEspecial = especial;
    }
    
    public void abreContaSimplificada(String nome){
        nomeCorretista = nome;
        saldo = 0.0;
        contaEspecial = false;
    }
    
    public void depositar(double valor){
        saldo += valor;
    }
    
    public void sacar(double valor){
        if(contaEspecial == false){
            if(valor <= saldo)
                saldo -= valor;
        }
        else{
            saldo -= valor; 
        }
    }
    
    public void mostrarDados(){
        System.out.println("O nome do corretista é "+ nomeCorretista);
        System.out.printf("O saldo é %.2f\n", saldo);
        if(contaEspecial){
            System.out.println("A conta é especial");
        }
        else{
            System.out.println("A conta é comum");
        }
    }
    
     public String getNomeCorretista() {
        return nomeCorretista;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean isContaEspecial() {
        return contaEspecial;
    }

}
