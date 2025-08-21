package aq3031713p1;

public class Estacionamento {
    private String nome;
    private String endereco;
    private String telefone;
    private double valor;
    private Veiculo vaga1;
    private Veiculo vaga2;
    private Veiculo vaga3;
    private Veiculo vaga4;
    private Veiculo vaga5;

    public Estacionamento(String nome, String endereço, String telefone, double valor) {
        this.nome = nome;
        this.endereco = endereço;
        this.telefone = telefone;
        this.valor = valor;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
    
    private void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    private void setVaga1(Veiculo vaga1) {
        this.vaga1 = vaga1;
    }

    private void setVaga2(Veiculo vaga2) {
        this.vaga2 = vaga2;
    }

    private void setVaga3(Veiculo vaga3) {
        this.vaga3 = vaga3;
    }

    private void setVaga4(Veiculo vaga4) {
        this.vaga4 = vaga4;
    }

    private void setVaga5(Veiculo vaga5) {
        this.vaga5 = vaga5;
    }
    
    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public double getValor() {
        return valor;
    }

    public Veiculo getVaga1() {
        return vaga1;
    }

    public Veiculo getVaga2() {
        return vaga2;
    }

    public Veiculo getVaga3() {
        return vaga3;
    }

    public Veiculo getVaga4() {
        return vaga4;
    }

    public Veiculo getVaga5() {
        return vaga5;
    }
    
    public void estacionarVeiculo(int vaga, Veiculo carro){
        switch (vaga) {
            case 1:
                if(vaga1 == null){
                    vaga1 = carro;
                }else{
                    System.out.println("Vaga Ocupada!");
                }
                
                break;
            case 2:
                if(vaga2 == null){
                    vaga2 = carro;
                }else{
                    System.out.println("Vaga Ocupada!");
                }
                break;
            case 3:
                if(vaga3 == null){
                    vaga3 = carro;
                }else{
                    System.out.println("Vaga Ocupada!");
                };
                break;
            case 4:
                if(vaga4 == null){
                    vaga4 = carro;
                }else{
                    System.out.println("Vaga Ocupada!");
                }
                break;
            case 5:
                if(vaga5 == null){
                    vaga5 = carro;
                }else{
                    System.out.println("Vaga Ocupada!");
                }
                break;
            default:
                System.out.println("Vaga Inválida.");
                break;
        }
    }
    
    public void liberarVeiculo(int vaga){
        switch (vaga) {
            case 1:
                if(vaga1 != null){
                    
                    notaFiscal(vaga1);
                    
                }
                else{
                    System.out.println("Não a carro nesta Vaga!");
                }
                break;
            case 2:
                if(vaga2 != null){
                    
                    notaFiscal(vaga2);
                    
                }
                else{
                    System.out.println("Não a carro nesta Vaga!");
                }
                break;
            case 3:
                if(vaga3 != null){
                    
                    notaFiscal(vaga3);
                    
                }
                else{
                    System.out.println("Não a carro nesta Vaga!");
                }
                break;
                
            case 4:
                if(vaga4 != null){
                    
                    notaFiscal(vaga4);
                    
                }
                else{
                    System.out.println("Não a carro nesta Vaga!");
                }
                break;
            case 5:
                if(vaga5 != null){
                    
                    notaFiscal(vaga5);
                    
                }
                else{
                    System.out.println("Não a carro nesta Vaga!");
                }
                break;
            default:
                System.out.println("Não temos está vaga(vagas 1 a 5)!");
                break;
        }
    }
    
    private void notaFiscal(Veiculo v){
        
        System.out.println("=-=-=-=-=-=-=-=-=-=-=--=");
        
        System.out.println("Nota Fiscal");
        
        System.out.println("Estacionamento: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("Endereço: " + endereco);
        System.out.println("Carro: " + v.getNome());
        System.out.println("Placa: " + v.getPlaca());
        System.out.println("Ano: " + v.getAno());
        if(v.isPequeno() == true){
            System.out.println("A pagar: " + valor);
        }else{
            System.out.println("A pagar: " + (valor * 1.25));
        }
        
        System.out.println("=-=-=-=-=-=-=-=-=-=-=--=");
        
        vaga1 = null;
        
    }
    
    
    
    
}
