
package com.mycompany.actividad3;

public class Reparaciones {
    private String fecha;
    private String mecanico;
    private double valor;
    
    public Reparaciones(String fecha, String mecanico, double valor) {
        this.fecha = fecha;
        this.mecanico = mecanico;
        this.valor = valor;
    }

    public String getFecha() {
        return fecha;
    }

    public String getMecanico() {
        return mecanico;
    }

    public double getValor() {
        return valor;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setMecanico(String mecanico) {
        this.mecanico = mecanico;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    
    public String darInformacion(){
        return getFecha()+" "+getMecanico()+" "+getValor();
    }   

}
