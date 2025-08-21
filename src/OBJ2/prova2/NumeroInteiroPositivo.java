package OBJ2.prova2;

import java.util.ArrayList;
import java.util.List;

public class NumeroInteiroPositivo implements Comparable<NumeroInteiroPositivo>{
    public enum Tipo {PAR, IMPAR};
    
    private int valor;
    private List<Integer> divisores;
    private boolean abundante;
    private Tipo tipo;

    public NumeroInteiroPositivo(int valor) {
        
        try{
            setValor(valor);
        }catch(Exception ex){
            ex.printStackTrace();
        }
        
        
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor)throws Exception {
        if(valor >= 0){
            this.valor = valor;
            setDivisores(valor);
            setAbundante(valor, divisores);
            setTipo(valor);
        }else{
            throw new Exception("Valor tem que ser maior que 0(valor > 0).");
        }
    }

    public List<Integer> getDivisores() {
        return divisores;
    }

    private void setDivisores(int valor) {
        
        divisores = new ArrayList<>();
        
        for(int i = valor / 2; i > 0;i--){
            if(valor % i == 0){
                divisores.add(i);
            }
        }
    }

    public boolean isAbundante() {
        return abundante;
    }

    private void setAbundante(int valor, List<Integer> divisores) {
        int aux = 0;
        for(int divisor : divisores){
            aux += divisor;
        }
        if(aux > valor){
            abundante = true;
        }else{
            abundante = false;
        }
    }

    public Tipo getTipo() {
        return tipo;
    }

    private void setTipo(int valor) {
        if(valor % 2 == 0){
            tipo = Tipo.PAR;
        }else{
            tipo = Tipo.IMPAR;
        }
    }
    
//    public void comparar(NumeroInteiroPositivo v){
//        if(v.getValor() > valor){
//            System.out.println(v.getValor() + " é maior");
//        }else{
//            System.out.println(valor + " é maior");
//        }
//    }

    @Override
    public int compareTo(NumeroInteiroPositivo t) {
        if(getValor() == t.getValor()){
            return 0;
        }
        if(getValor() > t.getValor()){
            return 1;
        }else{
            return -1;
        }
    }
    
    
    
    

    @Override
    public String toString() {
        return "NumeroInteiroPositivo: " + "\nvalor=" + getValor() + "\ndivisores=" + getDivisores() + "\nabundante=" + isAbundante() + "\ntipo=" + getTipo() + '\n';
    }
    
    
    
}
