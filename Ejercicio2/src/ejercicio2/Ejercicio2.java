
package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        float valor1, valor2, resultado;
        char operacion;       
        Scanner lector = new Scanner(System.in);
        
        System.out.print("Ingrese el primer número: ");
        valor1 = lector.nextFloat();
        System.out.print("Ingrese el segundo número: ");
        valor2 = lector.nextFloat();
        System.out.println("Operaciones");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.print("Ingrese el número de la operación que desea realizar: ");
        operacion = lector.next().charAt(0);
        
        switch(operacion){
            case '1':
                resultado = valor1+valor2;
                System.out.println("El resultado es: " +resultado);
                break;
            case '2':
                resultado = valor1-valor2;
                System.out.println("El resultado es: " +resultado); 
                break;
            case '3':
                resultado = valor1*valor2;
                System.out.println("El resultado es: " +resultado); 
                break;
            case '4':
                if (valor2 != 0) {
                    resultado = valor1/valor2;
                    System.out.println("El resultado es: " +resultado);                    
                }
                else{
                    System.out.println("¡Error! no se puede dividir por cero");                   
                }
                break;                   
            default :  
                System.out.println("¡Error! opción no valida");
        }

    }
    
}
