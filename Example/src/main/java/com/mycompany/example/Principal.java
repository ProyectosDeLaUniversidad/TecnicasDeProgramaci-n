
package com.mycompany.example;

import java.util.List;

public class Principal {

    public static void main(String[] args) {
        //Declarativa
        List<Integer> numeros = List.of(11,8,9,15,39,1,4,83);
        
        int contador = 0;
        for (int numero: numeros) {
            if (numero>10) {
                contador++;
            }
        }
        System.out.println("Forma declarativa "+contador);
        
        //Imperativa
        Long resultado = numeros.stream().filter(num -> num >10).count();
        System.out.println("Forma Imperativa "+resultado);
    }
    
}
