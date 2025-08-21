package aq3031713p1;

public class Main2 {
    
    public static void main(String[] args) {
        
    
        Veiculo fusca = new Veiculo("Fusca", 1969, "FKK-0954", true);

        Veiculo opala = new Veiculo("Opala", 1981, "MES-1620", true);

        Veiculo ram = new Veiculo("Ram", 2023, "DNH-1432", false);

        Estacionamento victorio = new Estacionamento("Victorio", "Rua: 29 de Agosto, N 154", "(19) 99797-6817", 10);

        victorio.estacionarVeiculo(1, fusca);

        victorio.estacionarVeiculo(1, ram);

        victorio.estacionarVeiculo(3, ram);

        victorio.estacionarVeiculo(5, opala);
        
        victorio.liberarVeiculo(1);
        
        victorio.setValor(20);
        
        victorio.liberarVeiculo(3);
        
        victorio.liberarVeiculo(2);
        
        victorio.estacionarVeiculo(1, ram);

    }
    
}
