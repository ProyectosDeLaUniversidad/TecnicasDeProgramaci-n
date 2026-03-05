
package com.mycompany.actividad4;

public class Empleado extends Persona{
    private int salario;

    public Empleado(String nombre, String telefono, String sexo, int edad, int salario) {
        super(nombre, telefono, sexo, edad);
        this.salario = salario;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int Salario) {
        this.salario = Salario;
    }    
}
