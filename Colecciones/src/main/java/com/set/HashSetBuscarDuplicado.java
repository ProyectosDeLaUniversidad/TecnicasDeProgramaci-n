
package com.set;

import java.util.HashSet;
import java.util.Set;

public class HashSetBuscarDuplicado {

    public static void main(String[] args) {
        String[] carro =  {"Toyota","Nissan","Renault","Kia","Spark","Renault","Kia","Spark"};
        Set<String> unicos = new HashSet<>();
        Set<String> duplicados = new HashSet<>();
        
        for(String car:carro){
            if (!unicos.add(car)) {
                duplicados.add(car);
            }
        }
        unicos.removeAll(duplicados);
        System.out.println(unicos.size()+" Marcas de tipo unico: "+unicos);
        System.out.println("Marcas que se repiten: "+duplicados);
    }
    
}
