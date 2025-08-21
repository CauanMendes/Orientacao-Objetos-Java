package exercicios.lista2013.cap2.ex24;

public class Data {
    private int dia;
    private int mes;
    private int ano;
    
    public Data(int dia, int mes, int ano){
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }
    
    public void exibirData(){
        System.out.println(dia + " / " + mes +  " / " + ano);
    }
    
    public void duplicaData(Data outraData) {
        this.dia = outraData.dia;
        this.mes = outraData.mes;
        this.ano = outraData.ano;
    }

}

