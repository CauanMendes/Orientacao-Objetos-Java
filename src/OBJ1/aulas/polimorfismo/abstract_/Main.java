package aulas.polimorfismo.abstract_;

public class Main {
    public static void main(String[] args) {
        //váriavel de superclasse pode receber referencia de objeto de subclasse
        Empregado emp1 = new Assalariado("João", "567.843.435.90", 4200.40);
        
        System.out.println(emp1.proventoSemanal());
        // a variável de super classe só tem acesso aos recursos definidos na superclasse
        
        System.out.println(emp1);
        
        Assalariado ass1;
        ass1 = (Assalariado) emp1;
        System.out.println(ass1.getSalario());
        
        System.out.println("==================================");
        
        Empregado emp2 = new Horista("Mario", "428.647.257-69", 55, 10.0);
        
        System.out.println(emp2);
        
        Empregado emp3 = new Comissionado("Cauan", "356.785.125-45", 4000.0, 10.0);
        
        System.out.println(emp3);
        
        Empregado emp4 = new ComissionadoAssalariado("Felipe", "356.785.125-45", 4000.0, 10.0, 4000);
        
     
        System.out.println(emp4);
        
        Empregado[] folhaSalarial = new Empregado[100];
        
        folhaSalarial[0] = emp1;
        folhaSalarial[3] = emp2;
        folhaSalarial[6] = emp3;
        folhaSalarial[15] = emp4;
        
        System.out.println("Processamento Folha Salaraial");
        System.out.println("Nome\t\tSalario");
        
        for(int i = 0; i< folhaSalarial.length; i++){
            if(folhaSalarial[i] != null){
                
                if(folhaSalarial[i] instanceof ComissionadoAssalariado){
                    ComissionadoAssalariado aux;
                    aux = (ComissionadoAssalariado) folhaSalarial[i];
                    aux.setSalario(aux.getSalario() * 1.10);
                }
                System.out.println(folhaSalarial[i].getNome() + "\t\t" + folhaSalarial[i].proventoSemanal());

                
                
            }
        }
        
        System.out.println("======================================");
        
        Empregado emp5 = new Horista("João", "567.843.435.90", 25, 10.0);
        
        Horista empregado;
        empregado = (Horista) emp5;
        
        System.out.println(empregado.equals(emp1));
        
        System.out.println(emp5.equals(emp1));
    }
}
