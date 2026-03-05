
package com.mycompany.ejemploexcepciones;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Clase2Excepciones {

    public static void main(String[] args){
        Calculadora cal = new Calculadora();
        String valor = JOptionPane.showInputDialog(null,"Ingresar Entero");
        String valor2 = JOptionPane.showInputDialog(null,"Ingresar Entero");
        try{
            double resultado = cal.dividir(valor, valor2);
            
            System.out.println(resultado);
        }
        catch(FormatoNumeroException nfe){
            System.out.println("Se detecto una excepción: ingrese un número válido"+nfe.getMessage());
            nfe.printStackTrace(System.out);
        }
        catch(DivisionPorZeroException ae){
            System.out.println("Capturamos la excepcion en tiempo de ejecución: "+ae.getMessage());
            main(args);
    }finally{
            System.out.println("Es opcional pero siempre se ejecuta haya o no excepcion");
        }
        System.out.println("Continuamos con el flujo de la aplicacion");
    } 
    
}
