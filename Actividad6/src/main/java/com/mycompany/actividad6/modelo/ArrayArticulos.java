
package com.mycompany.actividad6.modelo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.JOptionPane;

public class ArrayArticulos {
    private ArrayList<Articulo> articulos;

    public ArrayArticulos() {
        this.articulos = new ArrayList<>();
        cargar();
    }
    
    public void adicionar (Articulo cat){
        this.articulos.add(cat);
    }
    
    public Articulo obtener(int posicion){
        return this.articulos.get(posicion);
    }
    
    public Articulo buscar(String nombre){
        for (int i = 0; i < articulos.size(); i++) {
            if (nombre.equals(articulos.get(i).getNombre())) {
                return articulos.get(i);
            }
        }
        return null;
    }
    
    public int getTamaño(){
        return this.articulos.size();
    }
    
    public void cargar(){
        try{
            File archivo = new File("Articulos.txt");
            if (archivo.exists()) {
                BufferedReader br = new BufferedReader(new FileReader("Articulos.txt"));
                String linea;
                while((linea=br.readLine())!=null){
                    StringTokenizer st = new StringTokenizer(linea, ",");
                    int id = Integer.parseInt(st.nextToken().trim());
                    String categoriaID = st.nextToken().trim();
                    String codigo = st.nextToken().trim();
                    String nombre = st.nextToken().trim();
                    double precioVenta = Double.parseDouble(st.nextToken().trim());
                    int stock = Integer.parseInt(st.nextToken().trim());
                    String descripcion = st.nextToken().trim();
                    String imagen = st.nextToken().trim();
                    String estado = st.nextToken().trim();
                    
                    Articulo a = new Articulo(id, categoriaID, codigo, nombre, precioVenta, stock, descripcion, imagen, estado);
                    
                    adicionar(a);
                }
                br.close();
            }
            else {
                JOptionPane.showMessageDialog(null, "EL ARCHIVO NO EXISTE");
            }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "SE PRODUJO UN ERROR"+e);
        }
    }
    
    public void guardar(){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter("Articulos.txt"));
            for (int i = 0; i < getTamaño(); i++) {
                pw.println(obtener(i).getId()+","+
                        obtener(i).getCategoriaID()+","+
                        obtener(i).getCodigo()+","+
                        obtener(i).getNombre()+","+
                        obtener(i).getPrecioVenta()+","+
                        obtener(i).getStock()+","+
                        obtener(i).getDescripcion()+","+
                        obtener(i).getImagen()+","+
                        obtener(i).getEstado()+",");
            }
            pw.close();
            JOptionPane.showMessageDialog(null, "OPERACION EXITOSA");
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "SE PRODUJO UN ERROR","AVISO",JOptionPane.ERROR_MESSAGE);
        }
    }
    
}
