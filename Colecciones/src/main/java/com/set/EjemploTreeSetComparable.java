
package com.set;

import com.modelo.Alumno;
import java.util.Comparator;
import static java.util.Comparator.comparing;
import java.util.Set;
import java.util.TreeSet;

public class EjemploTreeSetComparable {

    public static void main(String[] args) {
        //Set<Alumno> alumno = new TreeSet<>((a,b)->b.compareTo(a));
        Set<Alumno> alumno = new TreeSet<>(comparing(Alumno::getNota).reversed());
        //List<Alumno> alumno = new LinkedList<>();
        alumno.add(new Alumno("Pedro", 4));
        alumno.add(new Alumno("Pedro", 1));
        alumno.add(new Alumno("Juan", 7));
        alumno.add(new Alumno("Geovanny", 5));
        alumno.add(new Alumno("Gabriel", 7));
        alumno.add(new Alumno("Cristian", 10));
        alumno.add(new Alumno("Pablo", 9));
        alumno.add(new Alumno("Jose", 8));
        alumno.add(new Alumno("Matias", 2));
        
        System.out.println(alumno.size()+" Estudiantes "+alumno);
    }
    
}
