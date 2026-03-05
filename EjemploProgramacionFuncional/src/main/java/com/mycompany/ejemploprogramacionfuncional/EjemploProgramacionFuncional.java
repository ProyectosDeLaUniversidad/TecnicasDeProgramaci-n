
package com.mycompany.ejemploprogramacionfuncional;

import java.util.Arrays;
import java.util.List;

public class EjemploProgramacionFuncional {
    
    public static void BuscarMedellinImperativo(final List<String> ciudad){
        boolean buscar = false;
        for (String ciu: ciudad) {
            if (ciu.equals("Medellin")) {
                buscar = true;
                break;
            }
        }
        System.out.println("Encontrada Medellin? "+buscar);
    }
    
    public static void BuscarMedellinDeclarativo(final List<String> ciudad){
        System.out.println("Encontrada Medellin? "+ciudad.contains("Medellin"));
    }

    public static void main(String[] args) {
        List<String> ciudad = Arrays.asList("Barranquilla","Bogota","Medellin","Cali","Cartagena");
        BuscarMedellinImperativo(ciudad);
        BuscarMedellinDeclarativo(ciudad);
    }
}
