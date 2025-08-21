
package exercicios.moraes2013.cap6.ex1;

class Automovel extends Veiculo {
    @Override
    public void listarVerificacoes() {
        System.out.println("Verificar óleo, pneus, motor e sistema elétrico do automóvel.");
    }

    @Override
    public void ajustar() {
        System.out.println("Ajustar os faróis, calibrar pneus e alinhar direção do automóvel.");
    }

    @Override
    public void limpar() {
        System.out.println("Limpar o exterior e interior do automóvel.");
    }

    public void mudarOleo() {
        System.out.println("Trocar o óleo do automóvel.");
    }
}
