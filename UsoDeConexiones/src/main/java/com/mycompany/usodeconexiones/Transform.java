
package com.mycompany.usodeconexiones;

import static com.mycompany.usodeconexiones.Gente.amigos;
import java.util.ArrayList;
import java.util.List;

public class Transform {

    public static void main(String[] args) {
        final List<String> uppercaseNames = new ArrayList<>();
        
        for (String name: amigos) {
            uppercaseNames.add(name.toUpperCase());
        }
        System.out.println(uppercaseNames);
        
        System.out.println();
        amigos.forEach(name -> uppercaseNames.add(name.toUpperCase()));
        System.out.println(uppercaseNames);
        
        System.out.println();
        amigos.stream().map(name-> name.toUpperCase()).forEach(name-> System.out.print(name +" "));
        
        System.out.println();
        amigos.stream().map(name-> name.length()).forEach(count-> System.out.print(count +" "));
        
        System.out.println();
        amigos.stream().map(String::toUpperCase).forEach(name-> System.out.print(name));
        
    }
    
}
