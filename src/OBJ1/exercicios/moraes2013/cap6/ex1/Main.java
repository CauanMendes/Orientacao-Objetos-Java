
package exercicios.moraes2013.cap6.ex1;

public class Main {
    public static void main(String[] args) {
               
        Veiculo bicicleta = new Bicicleta();
        bicicleta.listarVerificacoes();
        bicicleta.ajustar();
        bicicleta.limpar();

        Automovel automovel = new Automovel();
        automovel.listarVerificacoes();
        automovel.ajustar();
        automovel.limpar();
        automovel.mudarOleo();
    }
}
