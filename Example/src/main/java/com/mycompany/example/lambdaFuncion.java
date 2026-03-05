
package com.mycompany.example;

public class lambdaFuncion {
    
    //Declaramos la interface
    //@FuncionalInterface
    interface operacion{
        //El metodo abstracto
        public double operacion(double x, double y);
    }
    
    public static void main(String[] args){
        //Expresion lambda
        operacion s =(x,y) -> x+y;
        operacion r =(x,y) -> x-y;
        operacion m =(x,y) -> x*y;
        operacion d =(x,y) -> x/y;
        System.out.println(s.operacion(8,30));
        System.out.println(r.operacion(8,30));
        System.out.println(m.operacion(8,30));
        System.out.println(d.operacion(8,30));
    }
}
