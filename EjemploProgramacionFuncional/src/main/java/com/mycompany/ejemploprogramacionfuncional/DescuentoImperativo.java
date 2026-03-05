
package com.mycompany.ejemploprogramacionfuncional;
import static com.mycompany.ejemploprogramacionfuncional.Precios.precios;

public class DescuentoImperativo {

    public static void main(String[] args) {
        double totalDescuento = 0.0;
        for (int precio: precios) {
            if (precio > 20) {
                totalDescuento += precio*0.9;
            }
        }
        System.out.println("El total de descuento "+totalDescuento);
    }
    
}
