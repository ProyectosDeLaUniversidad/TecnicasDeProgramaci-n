
package com.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class EjemploHashMap {

    public static void main(String[] args) {
        //Map<String, String> coleccionMap = new HashMap<>();
        //Map<Object, Object> coleccionMap = new HashMap<>();
        Map<String, Object> coleccionMap = new HashMap<>();
        //coleccionMap.put("Manzana","Verde");
        //System.out.println(coleccionMap.get("Manzana"));
        coleccionMap.put("Nombre","Huber");
        coleccionMap.put("Apellido","Arroyave");
        coleccionMap.put("ApellidoPaterno","Rojas");
        coleccionMap.put("Correo","huber@gmail.com");
        coleccionMap.put(null,"3");
        coleccionMap.put(null,"34");
        
        Map<String, String> direccion = new HashMap<>();
        
        direccion.put("Pais", "Brasil");
        direccion.put("Estado", "Brasilia");
        direccion.put("Cuidad", "Favelas");
        direccion.put("Calle", "Guacamaya");
        direccion.put("Numero", "30-15");
        
        coleccionMap.put("direccion", direccion);
        
        System.out.println("Persona: "+coleccionMap);
        
//        String nombre = coleccionMap.get("Nombre");
//        String apellido = coleccionMap.get("ApellidoPaterno");
//        System.out.println(nombre);
//        System.out.println(apellido);
        
//        String apellidoPaterno = coleccionMap.remove("ApellidoPaterno");
//        
//        System.out.println("Eliminado: "+apellidoPaterno);
//        
//        System.out.println("Persona: "+coleccionMap);
        boolean coleccionM = coleccionMap.remove("ApellidoPaterno", "Rojas");
        
        System.out.println("Eliminado: "+coleccionM);
        System.out.println(coleccionMap);
        
        boolean contenido = coleccionMap.containsKey("ApellidoPaterno");
        
        System.out.println("Esta contenido en la lista: "+contenido);
        
        contenido = coleccionMap.containsValue("huber@gmail.com");
        
        System.out.println("El valor esta contenido en la lista por una o mas claves: "+contenido);
        
        System.out.println("------VALUES------");
        
        Collection<Object> valores = coleccionMap.values();
        
        for (Object v: valores) {
            System.out.println("Valores: "+v);
        }
        
        System.out.println("------KEYS------");
        
//        Set<Object> llaves = coleccionMap.keySet();
//        
//        for (Object v: llaves) {
//            System.out.println("Valores: "+v);
//        }
        
        System.out.println("------KEYSET------");
        for(String llave: coleccionMap.keySet()){
            Object valor = coleccionMap.get(llave);
            if(valor instanceof Map){
                String nom = (String) coleccionMap.get("Nombre");
                Map<String, String> direccionMap = (Map<String, String>) valor;
                System.out.println("El país de " + nom + ": "+ direccionMap.get("pais"));
                System.out.println("El estado de " + nom + ": " + direccionMap.get("estado"));
                System.out.println("La ciudad de " + nom + ": " + direccionMap.get("ciudad"));
            } 
            else {
                System.out.println(llave + " => " + valor);
            }
        }
        System.out.println("------java 8 forEach------");
        coleccionMap.forEach((llave, valor) ->{System.out.println(llave + " => " + valor);
        });
        System.out.println("Total: "+coleccionMap.size());
        System.out.println("Vacia: "+!coleccionMap.isEmpty());
        boolean b3 = coleccionMap.replace("Nombre", "Huber", "Elizabeth");
        
        System.out.println("Reemplazado: "+b3);
        System.out.println(coleccionMap);
    }
    
}
