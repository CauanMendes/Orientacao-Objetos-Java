package exercicios.lista2013.cap2.ex33;

public class Main {
    public static void main(String[] args) {
        RestauranteCaseiro restaurante = new RestauranteCaseiro();

        restaurante.adicionaRefeicao(0, 2.5);
        restaurante.adicionaRefri2L(0, 1);
        restaurante.adicionaCerveja(1, 2);
        restaurante.adicionaSobremesa(2, 1);

        restaurante.exibeTotalMesas();

        restaurante.adicionaRefeicao(15, 3.0); // Mesa inválida

        restaurante.exibeTotalMesas();
    }
}
