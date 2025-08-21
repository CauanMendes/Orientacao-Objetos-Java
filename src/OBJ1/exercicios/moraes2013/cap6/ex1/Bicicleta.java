
package exercicios.moraes2013.cap6.ex1;

class Bicicleta extends Veiculo {
    
    @Override
    public void listarVerificacoes() {
        System.out.println("Verificar freios, corrente e pressão dos pneus da bicicleta.");
    }

    @Override
    public void ajustar() {
        System.out.println("Ajustar freios e corrente da bicicleta.");
    }

    @Override
    public void limpar() {
        System.out.println("Limpar a estrutura e corrente da bicicleta.");
    }
}