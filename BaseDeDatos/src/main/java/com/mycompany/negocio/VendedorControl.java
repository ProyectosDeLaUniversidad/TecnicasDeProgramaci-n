
package com.mycompany.negocio;

import com.mycompany.datos.VendedorDAO;
import com.mycompany.modelo.Vendedor;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class VendedorControl {
    private final VendedorDAO DATOS;
    private Vendedor vend;
    private DefaultTableModel modeloTabla;
    public int registrosMostrados;

    public VendedorControl() {
        this.DATOS = new VendedorDAO();
        this.vend = new Vendedor();
        this.registrosMostrados = 0;
    }
    
    public DefaultTableModel listar(String texto) {
        List<Vendedor> lista = new ArrayList();
        lista.addAll(DATOS.listar(texto));
        String[] titulos = {"Documento", "Nombre", "Apellido", "Ciudad"};
        this.modeloTabla = new DefaultTableModel(null, titulos);
        
        String estado;
        String[] registro = new String[4];
        
        this.registrosMostrados = 0;
        
        for (Vendedor item : lista) {
            registro[0] = Integer.toString(item.getId());
            registro[1] = item.getNombre();
            registro[2] = item.getApellido();
            registro[3] = item.getCiudad();
            this.modeloTabla.addRow(registro);
            this.registrosMostrados = this.registrosMostrados + 1;
        }
        return this.modeloTabla;
    }
    
    public String insertar(int Documento, String nombre, String apellido, String Ciudad) {
        if (DATOS.existe(nombre)) {
            return "El registro ya existe";
        } else {
            vend.setId(Documento);
            vend.setNombre(nombre);
            vend.setApellido(apellido);
            vend.setCiudad(Ciudad);
            if (DATOS.insertar(vend)) {
                return "OK";
            } else {
                return "Error al registrar la categoria";
            }
        }
    }
    
    public int total(){
        return DATOS.total();
    }
    
    public int totalMostrados(){
        return this.registrosMostrados;
    }
}
