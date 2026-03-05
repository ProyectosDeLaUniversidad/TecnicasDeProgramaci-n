
package com.mycompany.ejemploprogramacionfuncional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ejemplo {

    public static void main(String[] args) {
        List<String> numeros = Arrays.asList("1","2","3","4","5","6","7","8","9","10");
        System.out.println("Lista original: "+numeros);
        List<Integer> numerosPares = numeros.stream()
                .map(m->Integer.valueOf(m))
                .filter(num->num%2==0)
                .collect(Collectors.toList());
        System.out.println("Lista numeros pares "+numerosPares);
        List<Integer> numerosImpares = numeros.stream()
                .map(m->Integer.valueOf(m))
                .filter(num->num%2==1)
                .collect(Collectors.toList());
        System.out.println("Lista numeros impares "+numerosImpares);
    }
    
}
