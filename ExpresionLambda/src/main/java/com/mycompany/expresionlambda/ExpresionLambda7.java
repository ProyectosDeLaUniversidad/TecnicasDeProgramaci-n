
package com.mycompany.expresionlambda;

import Comparadores.ComparadorApellido;
import Comparadores.ComparadorNombre;
import Dominio.Operacion;
import Dominio.Persona;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ExpresionLambda7 {

    public static void main(String[] args) {
        List<String> listaPersonas = new ArrayList<>();
        
        listaPersonas.add("Geovanny");
        listaPersonas.add("Jhonatan");
        listaPersonas.add("Catalina");
        listaPersonas.add("Ana");
        
        Collections.sort(listaPersonas,(String p1, String p2)-> p1.compareTo(p2));
        
        for (String elemento: listaPersonas) {
            System.out.println(elemento);
        }
    }
}
