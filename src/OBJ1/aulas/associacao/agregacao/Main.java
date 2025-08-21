package aulas.associacao.agregacao;

public class Main {
    public static void main(String[] args) {
        Empresa google = new Empresa("Google Inc.");
        google.mostrarInfo();
        
        Profissional cauan = new Profissional("Cauan");
        Profissional fernanda = new Profissional("Fernanada");
        
        cauan.mostrarInfo();
        fernanda.setEmpresa(google);
        fernanda.mostrarInfo();
    }
}
