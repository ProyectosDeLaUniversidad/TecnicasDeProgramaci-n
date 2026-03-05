
package informacion;
import java.util.Scanner;

public class Informacion {

    public static void main(String[] args) {
        String nom, dire, tel;
        Scanner lector = new Scanner(System.in);
        
        System.out.print("Ingrese el nombre: ");
        nom = lector.nextLine();
        System.out.print("Ingrese la dirección: ");
        dire = lector.nextLine();
        System.out.print("Ingrese el teléfono: ");
        tel = lector.nextLine();
        
        System.out.println("");
        System.out.println("El nombre es: " +nom);
        System.out.println("La dirección es: " +dire);
        System.out.println("El teléfono es: " +tel);              
    }
    
}
