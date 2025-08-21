package exercicios.campos2012.cap5;

import java.util.Scanner;
public class EX15 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        char sexo = '-';
        char resposta = '-';
        int repsim = 0;
        int repnao = 0;
        int repsimF = 0;
        double porcenthomemN = 0.0;
        double qtdhomem = 0.0;
        double qtdhomemN = 0.0;
        
        for(int i = 0; i < 10; i++){
        
            System.out.print("Informe o sexo(M - Masculino; F - Feminino): ");
            sexo = console.nextLine().charAt(0);
            System.out.print("Informe sua Resposta(S - Sim; N - Não): ");
            resposta = console.nextLine().charAt(0);
            
            if(sexo == 'M' || sexo == 'm'){
                qtdhomem++;
                if(resposta == 'N' || resposta == 'n'){
                    qtdhomemN++;
                }
            }
            
            if(resposta == 'S' || resposta == 's'){
                repsim++;
                if(sexo == 'F' || sexo == 'f'){
                    repsimF++;
                }
            }
            if(resposta == 'N' || resposta == 'n'){
                repnao++;
            }
        }
        
        porcenthomemN = (qtdhomemN / qtdhomem) * 100;
        
        System.out.println(repsim +" Responderam Sim");
        System.out.println(repnao +" Responderam Não");
        System.out.println(repsimF +" Mulheres Responderam Sim");
        System.out.println(porcenthomemN + "% dos homens responderam Não");
        
    }
    
}