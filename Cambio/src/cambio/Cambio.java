
package cambio;
import java.util.Scanner;

public class Cambio {

    public static void main(String[] args) {
        float pesCol, dol;
        Scanner lector = new Scanner(System.in);
        
        System.out.println("Conversor de dólares a pesos colombianos ");
        System.out.println("Ingrese la cantidad de dólares que desea cambiar:");
        dol = lector.nextFloat();
       
        pesCol = (float) (dol * 4000);                
        
        System.out.println("El cambio es de " +pesCol +" pesos colombianos");
                
    }
    
}
