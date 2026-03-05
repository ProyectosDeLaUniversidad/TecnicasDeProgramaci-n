
package com.mycompany.actividad3;

public class Vehiculo extends Reparaciones implements Seguros{
    private String placa, marca;
    private int modelo;

    public Vehiculo(String placa,String marca, int modelo,String fecha, String mecanico, double valor) {
        super(fecha, mecanico, valor);
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
    }
    

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }
   
    @Override
    public String darInformacion(){
        return super.darInformacion()+" "+getPlaca()+" "+getMarca()+" "+getModelo();
    }

    @Override
    public void mostrarPoliza() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
