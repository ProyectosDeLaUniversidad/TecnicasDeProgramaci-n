
package com.mycompany.usodeconexiones;
import static com.mycompany.usodeconexiones.Gente.amigos;
import java.util.function.Consumer;

public class Interation {

    public static void main(String[] args) {
        /*for (int i = 0; i < amigos.size(); i++) {
            System.out.println(amigos.get(i));
        }
        
        System.out.println("------------------");
        
        for(String name: amigos){
            System.out.println(name);
        }
        
        System.out.println();
        
        System.out.println("Comienzo------------------");
        
        amigos.forEach(new Consumer<String>() {
            @Override
            public void accept(final String name) {
                System.out.println(name);
            }
        });
        
        System.out.println("Finaliza------------------");
        
        System.out.println();
        */
        System.out.println("Comienzo Expresion Lambda------------------");
        
        amigos.forEach((final String name)->System.out.println(name));
        
        System.out.println("Finaliza Expresion Lambda------------------");
        
        System.out.println();
        
        amigos.forEach((name)->System.out.println(name));
        
        System.out.println();
        
        amigos.forEach(name -> System.out.println(name));
        
        System.out.println();
        
        amigos.forEach(System.out::println);
    }
}
