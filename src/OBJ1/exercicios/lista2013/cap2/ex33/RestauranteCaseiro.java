package exercicios.lista2013.cap2.ex33;

public class RestauranteCaseiro {

    private MesaRestaurante[] mesas;
    private static final int NUM_MESAS = 6;

    public RestauranteCaseiro() {
        mesas = new MesaRestaurante[NUM_MESAS];
        for (int i = 0; i < NUM_MESAS; i++) {
            mesas[i] = new MesaRestaurante();
        }
    }

    private boolean mesaValida(int numeroMesa) {
        if (numeroMesa < 0 || numeroMesa >= NUM_MESAS) {
            System.out.println("Mesa " + numeroMesa + " é inválida.");
            return false;
        }
        return true;
    }

    public void adicionaRefeicao(int numeroMesa, double kgRefeicao) {
        if (mesaValida(numeroMesa)) {
            mesas[numeroMesa].adicionaRefeicao(kgRefeicao);
        }
    }

    public void adicionaRefri2L(int numeroMesa, int quantidade) {
        if (mesaValida(numeroMesa)) {
            mesas[numeroMesa].adicionaRefri2L(quantidade);
        }
    }

    public void adicionaRefri600Ml(int numeroMesa, int quantidade) {
        if (mesaValida(numeroMesa)) {
            mesas[numeroMesa].adicionaRefri600Ml(quantidade);
        }
    }

    public void adicionaRefriLata(int numeroMesa, int quantidade) {
        if (mesaValida(numeroMesa)) {
            mesas[numeroMesa].adicionaRefriLata(quantidade);
        }
    }

    public void adicionaSobremesa(int numeroMesa, int quantidade) {
        if (mesaValida(numeroMesa)) {
            mesas[numeroMesa].adicionaSobremesa(quantidade);
        }
    }

    public void adicionaCerveja(int numeroMesa, int quantidade) {
        if (mesaValida(numeroMesa)) {
            mesas[numeroMesa].adicionaCerveja(quantidade);
        }
    }

    public void exibeTotalMesas() {
        for (int i = 0; i < NUM_MESAS; i++) {
            double total = mesas[i].calcTotal();
            System.out.printf("Total da mesa %d: R$ %.2f%n", i, total);
        }
    }
}
