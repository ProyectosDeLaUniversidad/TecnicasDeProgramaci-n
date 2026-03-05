
package com.mycompany.expresionlambda;

import Comparadores.ComparadorApellido;
import Comparadores.ComparadorNombre;
import Dominio.Operacion;
import Dominio.Persona;
import java.util.ArrayList;
import java.util.Comparator;

public class ExpresionLambda6 {

    public static void main(String[] args) {
        Operacion operacion = (double x1, double x2)->(x1+x2)/2;
        System.out.println(operacion.calcular(6, 2));
    }
}
