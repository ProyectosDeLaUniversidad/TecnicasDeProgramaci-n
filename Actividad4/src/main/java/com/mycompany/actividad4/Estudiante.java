
package com.mycompany.actividad4;

public class Estudiante extends Empleado{
    private double nota;
    
    public Estudiante(String nombre, String telefono, String sexo, int edad, int salario, double nota) {
        super(nombre, telefono, sexo, edad, salario);
        this.nota = nota;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
        
    public void showInfo(){
        System.out.println("Nombre: "+this.getNombre());
        System.out.println("Edad: "+this.getEdad());
        System.out.println("Sexo: "+this.getSexo());
        System.out.println("Telefono: "+this.getTelefono());
        System.out.println("Nota: "+this.nota);
        System.out.println("Salario: "+this.getSalario());
    }
}
