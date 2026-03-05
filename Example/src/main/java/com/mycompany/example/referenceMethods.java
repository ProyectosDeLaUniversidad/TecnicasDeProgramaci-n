
package com.mycompany.example;

import java.util.function.Consumer;

public class referenceMethods {

    public static void main(String[] args) {
        //Utilizamos la interfaz consumer que tiene un unico metodo 
    // denominado accept y el cual recibe un parametro y no devuelve nada
    Consumer<String> consumidor = x -> System.out.println(x);
    consumidor.accept("Bienvenido a Tecnica");
    
    procesar(x -> System.out.println(x), "Bienvenido Huber");
   
    //pasamos como referencia la funcion que se encuentra en nuestra aplicacion
    procesar(referenceMethods::saludar, "Bienvenido Huber");
    }
    
    public static<T> void procesar(Consumer<T> expresion, T mensaje){
        expresion.accept(mensaje); 
    }
    
    //Vamos a disponer de otro metodo en la misma clase, que cumple
    //con el patron de la expresion lambda(recibe un parametro y no devulve nada)
    public static void saludar(String saludo){
        System.out.println("************************");
        System.out.println(saludo);
        System.out.println("************************");
    }
}
