
package exercicios.lista2013.cap2.ex30;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        if (dataValida(dia, mes, ano)) {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        }
        else{
            System.out.println("Data Inválida");
        }
        
    }

    private boolean dataValida(int dia, int mes, int ano) {
        if (ano < 1 || mes < 1 || mes > 12) {
            return false;
        }
        int diasNoMes = diasNoMes(mes, ano);
        return dia > 0 && dia <= diasNoMes;
    }

    public boolean isBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }

    public int diasNoMes(int mes, int ano) {
        switch (mes) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isBissexto(ano) ? 29 : 28;
            default:
                return 0;
        }
    }

    public void exibirData() {
        if (dataValida(dia, mes, ano)) {
            System.out.printf("%02d/%02d/%04d\n", dia, mes, ano);
        }
    }
}

