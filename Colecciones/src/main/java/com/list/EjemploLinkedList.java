
package com.list;

import com.modelo.Alumno;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class EjemploLinkedList {

    public static void main(String[] args) {
        LinkedList<Alumno> alum = new LinkedList<>();
        System.out.println(alum+",size: "+alum.size());
        System.out.println("Esta vacia: "+alum.isEmpty());
        alum.add(new Alumno("Juan", 5));
        alum.add(new Alumno("Ramon", 10));
        alum.add(new Alumno("Fernando", 2));
        alum.add(new Alumno("Ramiro", 8));
        alum.add(new Alumno("Ana", 7));
        System.out.println(alum+",size: "+alum.size());
        alum.addFirst(new Alumno("Angie", 8));
        alum.addLast(new Alumno("Cristian", 10));
        System.out.println(alum+"\n,size: "+alum.size());
        System.out.println("Primer elemento: "+alum.getFirst());
        System.out.println("Ultimo elemento: "+alum.getLast());
        System.out.println("Tercer elemento: "+alum.get(2));
        alum.removeFirst();
        alum.removeLast();
        alum.remove(new Alumno("Ramiro", 8));
        System.out.println(alum+",size: "+alum.size());
        Alumno b = new Alumno("Diego", 1);
        alum.addLast(b);
        System.out.println("Indice de Diego: "+alum.indexOf(b));
        alum.remove(2);
        System.out.println(alum+",size: "+alum.size());
        System.out.println("Indice de Diego: "+alum.indexOf(b));
        
        alum.set(3, new Alumno("Francisco", 6));
        System.out.println(alum+",size: "+alum.size());
        System.out.println();
        
        ListIterator<Alumno> cIt = alum.listIterator();
        while (cIt.hasNext()) {            
            Alumno c =cIt.next();
            System.out.println(c);
        }
        System.out.println();
        System.out.println("Anterior");
        while (cIt.hasPrevious()) {            
            Alumno c =cIt.previous();
            System.out.println(c);
        }
        
    }
}
