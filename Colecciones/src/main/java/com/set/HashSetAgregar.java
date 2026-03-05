
package com.set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HashSetAgregar {

    public static void main(String[] args) {
        //Set<String> cadena = new HashSet<>();
        List<String> cadena = new ArrayList<>();
        System.out.println(cadena.add("Uno"));
        System.out.println(cadena.add("Dos"));
        System.out.println(cadena.add("Tres"));
        System.out.println(cadena.add("Cuatro"));
        System.out.println(cadena.add("Cinco"));
        System.out.println(cadena.add("Seis"));
        
        boolean duplicado = cadena.add("Cinco");
        System.out.println("Permite elementos duplicados "+duplicado);
        System.out.println(cadena);
    }
    
}
