package aulas.classe.referencia;

public class Main {
    public static void main(String[] args) {
        int var = 13;
        System.out.println("Var: "+ var);
        
        Operador op = new Operador();
        
        op.zerarInteiro(var);
        
        System.out.println("Var: "+ var);
        
        ValorInteiro vInt = new ValorInteiro(51);
        
        System.out.println("vInt getValor(): " + vInt.getValor());
        
        op.zerarValorInteriro(vInt);
        
        System.out.println("vInt getValor(): " + vInt.getValor());
        
        
    }
}
