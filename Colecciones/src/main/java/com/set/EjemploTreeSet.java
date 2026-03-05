
package com.set;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;        

public class EjemploTreeSet {

    public static void main(String[] args) {
        Set<String> lista = new TreeSet<>((a,b)->b.compareTo(a));
        lista.add("Uno");
        lista.add("Uno");
        lista.add("Dos");
        lista.add("Tres");
        
        System.out.println(lista);
        Set<Integer> numeros = new TreeSet<>(Comparator.reverseOrder());
        
        numeros.add(5);
        numeros.add(9);
        numeros.add(96);
        numeros.add(45);
        numeros.add(1);
        numeros.add(54);
        numeros.add(190);
        
        System.out.println(numeros);
    }
}
