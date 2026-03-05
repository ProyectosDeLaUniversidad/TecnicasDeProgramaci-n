
package com.mycompany.expresionlambda;

import Comparadores.ComparadorApellido;
import Comparadores.ComparadorNombre;
import Dominio.Persona;
import java.util.ArrayList;

public class ExpresionLambda2 {

    public static void main(String[] args) {
        ArrayList<Persona> listaPersonas = new ArrayList<>();
        
        listaPersonas.add(new Persona("Geovanny", "Mendoza",22));
        listaPersonas.add(new Persona("Jhonatan", "Granda",25));
        listaPersonas.add(new Persona("Catalina", "Hernandez",27));
        //listaPersonas.sort(new ComparadorNombre());
        listaPersonas.sort(new ComparadorApellido());
        for (Persona p: listaPersonas) {
            System.out.printf("Persona %s %s %s %n",p.getNombre(),p.getApellido(),p.getEdad());
        }
    }
}
