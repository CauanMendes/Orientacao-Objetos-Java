package exercicios.teixeira2012.cap6.ex2;

public class Conta {
private String titular;
    private double saldo;
    public Conta(String titular) {
        setTitular(titular);
        saldo = 0.0;
    }
    public double getSaldo() {
        return saldo;
    }
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
    
    
}
