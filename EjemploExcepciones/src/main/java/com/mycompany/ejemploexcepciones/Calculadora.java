
package com.mycompany.ejemploexcepciones;

public class Calculadora {
    public double dividir (int valor1, int valor2)throws DivisionPorZeroException{
        if (valor2 == 0) {
            throw new DivisionPorZeroException("No se púede dividir por cero");
        }
        return valor1/(double)valor2;
    }
    
    public double dividir (String valor1, String valor2)throws DivisionPorZeroException,FormatoNumeroException{
        try{
            int num1 = Integer.parseInt(valor1);
            int num2 = Integer.parseInt(valor2);
            return this.dividir(num1, num2);
        }
        catch(NumberFormatException e){
            throw new FormatoNumeroException("Ingrese numero en ambos valores");
        }
    }

}
