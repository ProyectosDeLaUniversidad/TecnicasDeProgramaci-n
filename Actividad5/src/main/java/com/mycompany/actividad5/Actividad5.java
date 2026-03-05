
package com.mycompany.actividad5;

import java.util.ArrayList;
import java.util.Scanner;


public class Actividad5 {

    public static void main(String[] args) {
        int cant, i=0, incremento;
        double porce;
        Scanner lector = new Scanner(System.in);
        
        ArrayList <Empleado> empleados = new ArrayList();
        Empleado emp = null;
        
        System.out.println("¿Cuántos empleados se registrarán?");
        cant = lector.nextInt();
        
        do{
            int id;
            String nombre;
            double salario;
            System.out.println("");
            System.out.printf("Empleado #%d:\n",i+1);
            System.out.println("Id: ");
            id = lector.nextInt();
            emp = empleados.stream().filter(empleado -> id == empleado.getId()).findFirst().orElse(null);
            if(emp != null){
                System.out.println("Id ya registrado");
                continue;
            }
            System.out.println("Nombre: ");
            lector.nextLine();
            nombre = lector.nextLine();
            System.out.println("Salario: ");
            salario = lector.nextDouble();
            empleados.add(new Empleado(id,nombre,salario));
            i++;
        }
        while(i<cant);
        
        System.out.println("");
        System.out.println("Introduzca el identificador del empleado que tendrá el incremento salarial");    
        incremento = lector.nextInt();
        emp = empleados.stream().filter(empleado -> incremento == empleado.getId()).findFirst().orElse(null);
        if(emp != null){
            System.out.println("Introduzca el porcentaje");    
            porce = lector.nextDouble();
            emp.setSalario(emp.getSalario() + (porce/100*emp.getSalario()));
        }
        else{
            System.out.println("¡Esto no existe!");
        }
        System.out.println();
        System.out.println("Lista de empleados");    
        empleados.forEach((e) -> e.showInfo());
    }
}
