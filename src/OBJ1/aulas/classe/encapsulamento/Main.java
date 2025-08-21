package aulas.classe.encapsulamento;

public class Main {
    public static void main(String[] args) {
        
        Pessoa cauan = new Pessoa(1.84, 'M');
        
        System.out.println("Altura: " + cauan.getAltura());
        System.out.println("Sexo: " + cauan.getSexo());
        System.out.printf("Peso Ideal: %.1f\n", cauan.getPesoIdeal());
        
        System.out.println("------------------");
        
        cauan.setAltura(1.90);
        cauan.setSexo('F');
        
        System.out.println("Altura: " + cauan.getAltura());
        System.out.println("Sexo: " + cauan.getSexo());
        System.out.printf("Peso Ideal: %.1f\n", cauan.getPesoIdeal());
           
    }
}
