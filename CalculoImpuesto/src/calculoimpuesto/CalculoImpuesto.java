
package calculoimpuesto;

import java.util.Scanner;

public class CalculoImpuesto {

    public static void main(String[] args) {
        float tasaDeImpuestos; 
        int subTotal, impuesto, dolares1, dolares2, dolares3, centavos1, centavos2, centavos3, total;
        Scanner lector = new Scanner(System.in);
       
        System.out.print("Introduzca el subtotal (en centavos):");
        subTotal = lector.nextInt();
        System.out.print("Introduzca el porcentaje de impuesto: ");
        tasaDeImpuestos = lector.nextFloat(); 
        System.out.println("");
        
        dolares1 = subTotal/100;
        centavos1 = subTotal%100;
        System.out.println("El subtotal es: " +dolares1 +" dólar(es)"  +" y " +centavos1 +" centavo(s)");
        
        impuesto = (int) ((subTotal*tasaDeImpuestos)/100f);
        dolares2 = impuesto/100;
        centavos2 = impuesto%100;
        System.out.println("El impuesto es de : " +dolares2 +" dólar(es)" +" y " +centavos2 +" centavo(s)");
        
        total =  subTotal + impuesto;        
        dolares3 = total/100;
        centavos3 = total%100;
        System.out.println("El total es de : " +dolares3 +" dólar(es)"  +" y " +centavos3 +" centavo(s)");
    }
    
}
