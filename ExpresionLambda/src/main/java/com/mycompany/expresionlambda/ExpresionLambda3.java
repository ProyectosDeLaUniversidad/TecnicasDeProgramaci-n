
package com.mycompany.expresionlambda;

import Comparadores.ComparadorApellido;
import Comparadores.ComparadorNombre;
import Dominio.Persona;
import java.util.ArrayList;
import java.util.Comparator;

public class ExpresionLambda3 {

    public static void main(String[] args) {
        ArrayList<Persona> listaPersonas = new ArrayList<>();
        
        listaPersonas.add(new Persona("Geovanny", "Mendoza",22));
        listaPersonas.add(new Persona("Jhonatan", "Granda",25));
        listaPersonas.add(new Persona("Catalina", "Hernandez",27));

        listaPersonas.sort(new Comparator<Persona>(){
            public int compare(Persona p1, Persona p2){
                if (p1.getEdad()==p2.getEdad()){
                    return 0;
                }else if(p1.getEdad()>p2.getEdad()){
                    return 1;
                }else{
                    return -1;
                }
            }
        });
        for (Persona p: listaPersonas) {
            System.out.printf("Persona %s %s %s %n",p.getNombre(),p.getApellido(),p.getEdad());
        }
    }
}
