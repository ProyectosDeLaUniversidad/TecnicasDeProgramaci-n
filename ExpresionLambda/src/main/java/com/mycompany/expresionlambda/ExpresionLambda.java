
package com.mycompany.expresionlambda;

import Dominio.Persona;
import java.util.ArrayList;
import java.util.Collections;

public class ExpresionLambda {

    public static void main(String[] args) {
        ArrayList<Persona> listaPersonas = new ArrayList<>();
        
        listaPersonas.add(new Persona("Geovanny", "Mendoza",22));
        listaPersonas.add(new Persona("Jhonatan", "Granda",25));
        listaPersonas.add(new Persona("Catalina", "Hernandez",27));
        
        Collections.sort(listaPersonas);
        
        for (Persona p: listaPersonas) {
            System.out.printf("Persona: %s %s %s %n",p.getNombre(),p.getApellido(),p.getEdad());
        }
    }
}
