package exercicios.lista2013.cap2.ex33;

public class MesaRestaurante {
    
    private double kgRefeicao;
    private int refri2L;
    private int refri600Ml;
    private int refriLata;
    private int sobremesa;
    private int cerveja;

    public void adicionaRefeicao(double kgRefeicao) {
        this.kgRefeicao += kgRefeicao;
    }

    public void adicionaRefri2L(int quantidade) {
        this.refri2L += quantidade;
    }

    public void adicionaRefri600Ml(int quantidade) {
        this.refri600Ml += quantidade;
    }

    public void adicionaRefriLata(int quantidade) {
        this.refriLata += quantidade;
    }

    public void adicionaSobremesa(int quantidade) {
        this.sobremesa += quantidade;
    }

    public void adicionaCerveja(int quantidade) {
        this.cerveja += quantidade;
    }
    
    public void zeraPedidos() {
        kgRefeicao = 0;
        refri2L = 0;
        refri600Ml = 0;
        refriLata = 0;
        sobremesa = 0;
        cerveja = 0;
    }
    
    public double calcTotal() {
        double total = 0;
        double precoRefeicaoPorKg = 25.0;
        double precoRefri2L = 10.0;
        double precoRefri600Ml = 5.0;
        double precoRefriLata = 4.0;
        double precoSobremesa = 7.0;
        double precoCerveja = 8.0;

        total += kgRefeicao * precoRefeicaoPorKg;
        total += refri2L * precoRefri2L;
        total += refri600Ml * precoRefri600Ml;
        total += refriLata * precoRefriLata;
        total += sobremesa * precoSobremesa;
        total += cerveja * precoCerveja;

        return total;
    }
}
