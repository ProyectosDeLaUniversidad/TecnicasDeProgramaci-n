
package com.list;

import com.set.*;
import com.modelo.Alumno;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import static java.util.Comparator.comparing;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class EjemploListComparableComparator {

    public static void main(String[] args) {
        //Set<Alumno> alumno = new HashSet<>();
        //Set<Alumno> alumno = new TreeSet<>();
        List<Alumno> alumno = new ArrayList<>();
        //List<Alumno> alumno = new LinkedList<>();
        alumno.add(new Alumno("Pedro", 4));
        alumno.add(new Alumno("Pedro", 4));
        alumno.add(new Alumno("Juan", 7));
        alumno.add(new Alumno("Geovanny", 5));
        alumno.add(new Alumno("Gabriel", 7));
        alumno.add(new Alumno("Cristian", 10));
        alumno.add(new Alumno("Pablo", 9));
        alumno.add(new Alumno("Jose", 8));
        alumno.add(new Alumno("Matias", 2));
        // Collections.sort(sa, (a, b) -> b.getNota().compareTo(a.getNota()));
        //alumno.sort((a, b) -> a.getNota().compareTo(b.getNota()));
        alumno.sort(comparing(Alumno::getName).reversed());
        System.out.println(alumno);
        
        //Collections.sort(alumno, (a,b)-> a.compareTo(b));
        //alumno.sort(Comparator.comparing(Alumno a)-> a.getName());
        System.out.println();
        System.out.println("Iterando usando stream con for each");
        alumno.forEach(System.out::println);
    }
    
}
