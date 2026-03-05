
package com.mycompany.ejemploprogramacionfuncional;

import static com.mycompany.ejemploprogramacionfuncional.Precios.precios;

public class DecuentoFuncional {

    public static void main(String[] args) {
        final double totalDescuentoPrecios =
                precios.stream()
                .filter(precio->precio>20)
                .mapToDouble(precio->precio*0.9)
                .sum();
        System.out.println("El total de descuento "+totalDescuentoPrecios);
    }
    
}
