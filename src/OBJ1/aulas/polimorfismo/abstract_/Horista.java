package aulas.polimorfismo.abstract_;

public class Horista extends Empregado{
    private int horasTrabalhadas;
    private double valorHora;

    public Horista(String nome, String cpf, int horasTrabalhadas, double valorHora) {
        super(nome, cpf);
        setHorasTrabalhadas(horasTrabalhadas);
        setValorHora(valorHora);
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setHorasTrabalhadas(int horasTrabalhadas) {
        if(horasTrabalhadas >= 0){
            this.horasTrabalhadas = horasTrabalhadas;
        }
        
    }

    public void setValorHora(double valorHora) {
        if(valorHora >= 0){
            this.valorHora = valorHora;
        }
        
    }

    @Override
    protected double proventoSemanal() {
        double resultado = 0.0;
        if(getValorHora() > 40){
            int horaExtra = getHorasTrabalhadas() - 40;
            resultado = 40 * getValorHora();
            resultado += horaExtra * (getValorHora() * 1.5);
        }else{
           resultado = getValorHora() * getHorasTrabalhadas();
        }
        
        
        return resultado;
    }
    
    
    
}
