package OBJ2.simulado2;

public class AtendimentoBanco{
    public static void main(String[] args) {
        
        
        Pessoa p1 = new Pessoa("João", "123.123.123-12");
        Pessoa p2 = new Pessoa("Ana", "123.123.123-13");
        Pessoa p3 = new Pessoa("Maria", "123.123.123-14");
        Pessoa p4 = new Pessoa("Carlos", "123.123.123-15");
        Pessoa p5 = new Pessoa("Luiz", "123.123.123-16");
        
        FilaDeEspera fila = new FilaDeEspera();
        
        Thread chegada = new Thread(() ->{
            try{
                fila.adicionarPessoa(p1);
                System.out.println("Pessoa 1");
                Thread.sleep(500);
                fila.adicionarPessoa(p2);
                System.out.println("Pessoa 2");
                Thread.sleep(500);
                fila.adicionarPessoa(p3);
                System.out.println("Pessoa 3");
                Thread.sleep(500);
                fila.adicionarPessoa(p4);
                System.out.println("Pessoa 4");
                Thread.sleep(500);
                fila.adicionarPessoa(p5);
                System.out.println("Pessoa 5");
                Thread.sleep(500);
                
            }catch(Exception ex){
                ex.printStackTrace();
            }
            
        });
        Thread caixa1 = new Thread(() ->{
            try{
                while(true){
                    fila.removerPessoa();
                    System.out.println("Caixa 1");
                    Thread.sleep(1500);
                }
                
            }catch(Exception ex){
                ex.printStackTrace();
            }
            
        });
        Thread caixa2 = new Thread(() ->{
            try{
                while(true){
                    fila.removerPessoa();
                    System.out.println("Caixa 2");
                    Thread.sleep(1500);
                }
            }catch(Exception ex){
                ex.printStackTrace();
            }           
        });
        Thread caixa3 = new Thread(() ->{
            try{
                while(true){
                    fila.removerPessoa();
                    System.out.println("Caixa 3");
                    Thread.sleep(1500);
                }
            }catch(Exception ex){
                ex.printStackTrace();
            }  
        });
        
        chegada.start();
        caixa1.start();
        caixa2.start();
        caixa3.start();
        
    }
}
