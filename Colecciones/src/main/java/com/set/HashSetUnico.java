
package com.set;

import com.modelo.Alumno;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class HashSetUnico {

    public static void main(String[] args) {
        //Set<Alumno> alumno = new HashSet<>();
        //Set<Alumno> alumno = new TreeSet<>();
        //List<Alumno> alumno = new ArrayList<>();
        List<Alumno> alumno = new LinkedList<>();
        alumno.add(new Alumno("Pedro", 4));
        alumno.add(new Alumno("Pedro", 4));
        alumno.add(new Alumno("Juan", 7));
        alumno.add(new Alumno("Geovanny", 5));
        alumno.add(new Alumno("Gabriel", 7));
        alumno.add(new Alumno("Cristian", 10));
        alumno.add(new Alumno("Pablo", 9));
        alumno.add(new Alumno("Jose", 8));
        alumno.add(new Alumno("Matias", 2));
        
        System.out.println("Iteracion con el toString");
        System.out.println(alumno);
        
        System.out.println("Iterando usando el for each");
        for(Alumno a: alumno){
            System.out.println(a);
        }
        
        System.out.println("Iterando usando el for clasico");
        System.out.println();
        for (int i = 0; i < alumno.size(); i++) {
            Alumno a = alumno.get(i);
            System.out.println(a.getName());
        }
        
        System.out.println();
        System.out.println("Iterando usando el while y el iterator");
        Iterator<Alumno> it =alumno.iterator();
        
        while(it.hasNext()){
            Alumno a = it.next();
            System.out.println(a.getName()+" "+a.getNota());
        }
        
        System.out.println();
        System.out.println("Iterando usando stream con for each");
        alumno.forEach(System.out::println);
    }
    
}
