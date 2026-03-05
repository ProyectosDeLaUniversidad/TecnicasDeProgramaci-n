/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package console;
import console.Console;
import java.util.Scanner;

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {       
        int n = 10;
        int array [] = new int [n];
        Scanner lector = new Scanner(System.in);
        
        for (int i = 0; i < array.length; i++) {
            System.out.print("ingrese el valor " + (i+1) +": ");
            array [i] = lector.nextInt();           
        }
        
        Console console = new Console(array);
        int resultado = console.readInteger();
        System.out.println("El valor mayor es: " +resultado);
    }
    
    
}
