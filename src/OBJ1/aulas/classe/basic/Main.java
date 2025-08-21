package aulas.classe.basic;

public class Main {
    public static void main(String[] args) {
        
        Pessoa usuario = new Pessoa(1.84, 'M');
        
        System.out.println(usuario.altura);
        System.out.println(usuario.sexo);
        System.out.println(usuario.pesoIdeal);
        
        
        //Erro lógico, na maioria das vezes os atributos de uma classe, 
        //logo as variáveis, deverão ser encapsulados (ocultas) para manter a integridade e segurança do objeto
        usuario.pesoIdeal = -1.0;
        System.out.println(usuario.pesoIdeal);
        
    }
}
