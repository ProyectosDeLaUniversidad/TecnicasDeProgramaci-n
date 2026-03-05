
package com.mycompany.actividad4;

import java.util.ArrayList;
import java.util.Scanner;

public class Actividad4 {

    public static void main(String[] args) {
        menu();
        
    }
    static void menu(){
        int opcion;
        Scanner lector = new Scanner(System.in);
        ArrayList <Estudiante> estudiantes = new ArrayList();
        System.out.println("\n\t ... MENÚ DE OPCIONES ...");
        System.out.println("1. Ingresar un estudiante");
        System.out.println("2. Mostrar a los estudiantes");
        System.out.println("3. Calcular el promedio de notas de los estudiantes");
        System.out.println("4. Calcular el promedio de salario de todas las mujeres mayores de 25 años");
        System.out.println("5. Nombre del estudiante que obtuvo la mayor nota");
        do{
            System.out.print("Ingrese la opción(1 a 5): ");
            opcion = lector.nextInt();
            switch(opcion){
                case 1:
                    ingEstu(lector,estudiantes);
                    break;
                case 2:
                    for(Estudiante e : estudiantes){
                    e.showInfo();
                    }
                    break;
                case 3:
                    promNotas(estudiantes);
                    break;
                case 4:
                    promSalMuj(estudiantes);
                    break;
                case 5:
                    mayorNota(estudiantes);
                    break;
            }
        }
        while(opcion < '1' || opcion > '5');
    }
    
    static void ingEstu(Scanner lector,ArrayList <Estudiante> estudiantes){
        lector.nextLine();
        System.out.println("Ingrese el nombre: ");
        String nombre = lector.nextLine();
        System.out.println("Ingrese la edad: ");
        int edad = lector.nextInt();
        lector.nextLine();
        System.out.println("Ingrese el sexo: ");
        String sexo = lector.nextLine();
        System.out.println("Ingrese el telefono: ");
        String telefono = lector.nextLine();
        System.out.println("Ingrese la nota: ");
        double nota = lector.nextDouble();
        System.out.println("Ingrese el salario: ");
        int salario = lector.nextInt();
        estudiantes.add(new Estudiante(nombre,telefono,sexo,edad,salario,nota));
    }
    static void promNotas(ArrayList <Estudiante> estudiantes){
        int i=0;
        double cont = 0;
        for(Estudiante e : estudiantes){
            cont += e.getNota();
            i++;
        }
        System.out.println("Promedio de Notas: " + cont/i);
    }
    static void promSalMuj(ArrayList <Estudiante> estudiantes){
    int cont = 0,i=0;
    double prom;
        for(Estudiante e : estudiantes){
            if(e.getEdad() > 25 && e.getSexo().equals("f")){
                cont += e.getSalario();
                i++;
            }
        }
        prom = cont/i;
        System.out.println("Promedio de salario mujeres mayores de 25 años: "+prom);
    }
    static void mayorNota(ArrayList <Estudiante> estudiantes){
        double may = 0;
        Estudiante mayorNota = null;
        for(Estudiante e : estudiantes){
            if(e.getNota() > may){
                may = e.getNota();
                mayorNota = e;
            }
        }
        System.out.println("Nombre de estudiante con mayor nota: " + mayorNota.getNombre() + ", la nota fue: "+ may );
    }
}
