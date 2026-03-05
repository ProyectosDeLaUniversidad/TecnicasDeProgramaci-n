
package com.mycompany.actividad3;

public class Cliente extends Vehiculo{
    private String nombre, genero;

    public Cliente(String nombre, String genero, String placa, String marca, int modelo, String fecha, String mecanico, double valor) {
        super(placa, marca, modelo, fecha, mecanico, valor);
        this.nombre = nombre;
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    @Override
    public String darInformacion(){
        return super.darInformacion()+" "+getNombre()+" "+getGenero();
    }
}
