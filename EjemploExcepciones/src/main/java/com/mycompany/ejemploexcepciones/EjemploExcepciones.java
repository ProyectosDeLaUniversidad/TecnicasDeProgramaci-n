
package com.mycompany.ejemploexcepciones;

public class EjemploExcepciones {

    public static void main(String[] args) {
        try{
            int division = 10/2;
            System.out.println(division);
        }
        catch(Exception e){
            System.out.println("Captura de la excepcion en tiempo de ejecucion: "+e.getMessage());
        }finally{
            System.out.println("Es opcional pero siempre se ejecuta haya o no excepcion");
        }
        System.out.println("Continuamos con el flujo de la aplicacion");
    }
}
