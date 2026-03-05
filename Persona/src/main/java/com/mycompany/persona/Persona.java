
package com.mycompany.persona;

import java.util.Scanner;

public class Persona {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        String nombre, sexo, telefono;
        int edad;
        char opc;
        
        System.out.print("Ingrese el nombre(/* para salir): ");
        nombre = lector.nextLine();
        
        while(!"/*".equals(nombre)){
            System.out.print("Ingrese la edad: ");
            edad = lector.nextInt();
        
            lector.nextLine();
            System.out.print("Ingrese el sexo: ");
            sexo = lector.nextLine();
        
            System.out.print("Ingrese el telefono: ");
            telefono = lector.nextLine();
            
            System.out.println("");
            System.out.print("Digite el siguiente nombre(/* para salir): ");
            nombre = lector.nextLine();
        }
        
        
        opc = menu();
        switch(opc){
            case '1':
                System.out.print("Nombre: ");
                nombre = lector.nextLine();
                System.out.print("edad: ");
                edad = lector.nextInt();
                System.out.print("Sexo: ");
                sexo = lector.nextLine();
                System.out.print("Telefono: ");
                telefono = lector.nextLine();
                break;
            case '2':
            System.out.println("\nNOMBRE\t\tSEXO\t\tTELEFONO");
                break;
            case '3':
                System.out.println("Promedio de las notas: ");
                break;
            case '4':
                System.out.println("Salario promedio de las mujeres mayores de 25 años: ");
                break;
            case '5':
                System.out.println("Estudiante con la mayor nota");
            default:
                break;        
        }

    }
    
    static char menu(){
        char opcion;
        Scanner lector = new Scanner(System.in);
        
        System.out.println("\n\t ... MENÚ DE oPCIONES ...");
        System.out.println("1. Ingresar un estudiante");
        System.out.println("2. Mostrar a los estudiantes");
        System.out.println("3. Calcular el promedio de notas de los estudiantes");
        System.out.println("4. Calcular el promedio de salario de todas las mujeres mayores de 25 años");
        System.out.println("5. Nombre del estudiante que obtuvo la mayor nota");
        do{
            System.out.print("Ingrese la opción(1 a 5): ");
            opcion = lector.next().charAt(0);
        }
        while(opcion < '1' || opcion > '5');
        return opcion;
    }
}


