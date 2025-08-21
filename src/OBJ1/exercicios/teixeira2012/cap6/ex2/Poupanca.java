
package exercicios.teixeira2012.cap6.ex2;

class Poupanca extends Conta implements Investimento {

    public Poupanca(String titular) {
        super(titular);
    }

    @Override
    public void reajustar(double taxa) {
        if (taxa > 0) {
            double novoSaldo = getSaldo() * (taxa / 100);
            depositar(novoSaldo);
        }
    }
}