
package OBJ2.exercicio.ex3;

public class ContemVogal {
    
    public void verifVogal(String str)throws Exception{
        if(!str.contains("a") && !str.contains("e") && !str.contains("i") && !str.contains("o") && !str.contains("u")){
            throw new Exception("Não contém vogal");
        }
    }
    
    public static void main(String[] args) {
        ContemVogal cv = new ContemVogal();
        try{
            cv.verifVogal("ffdsf");
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
        
    }
    
}
