import java.util.ArrayList;
import java.util.Random;

/**
 * Ejemplo de ArrayList
 * 
 * @author García Cruz Raúl Osmar
 * @version 1.0
 */
public class Test
{
    public static void main(){
        ArrayList<Dado> misDados = new ArrayList();
        Random rmd = new Random();
        
        for (int i = 0; i<5; i++){
            misDados.add(new Dado(6));
        }
        
        for(Dado d: misDados){
            System.out.println(d);
        }
         
        System.out.println("Con Lambda");
        misDados.forEach(d -> System.out.println(d));
    }
    
}
