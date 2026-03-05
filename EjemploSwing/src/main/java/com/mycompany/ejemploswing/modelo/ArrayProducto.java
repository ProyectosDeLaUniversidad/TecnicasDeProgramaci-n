
package com.mycompany.ejemploswing.modelo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.JOptionPane;

public class ArrayProducto {
    
    private ArrayList<Producto> productos;
    
    public ArrayProducto() {
        productos = new ArrayList<Producto>();
        cargar();
    }
    
    public void adicionar (Producto p){
        productos.add(p);
    }
    
    public Producto obtener(int posicion){
        return productos.get(posicion);
    }
    
    public Producto buscar(String codigo){
        for (int i = 0; i < productos.size(); i++) {
            if (codigo.equals(productos.get(i).getCodigo())) {
                return productos.get(i);
            }
        }
        return null;
    }
    
    public int getTamaño(){
        return productos.size();
    }
    
    public void eliminar(Producto p){
        productos.remove(p);
    }
    
    public void cargar(){
        try{
            File archivo = new File("Productos.txt");
            if (archivo.exists()) {
                BufferedReader br = new BufferedReader(new FileReader("Productos.txt"));
                String linea;
                while((linea=br.readLine())!=null){
                    StringTokenizer st = new StringTokenizer(linea, ",");
                    String codigo = st.nextToken().trim();
                    String descripcion = st.nextToken().trim();
                    String categoria = st.nextToken().trim();
                    int stock = Integer.parseInt(st.nextToken().trim());
                    double precio = Double.parseDouble(st.nextToken().trim());
                    
                    Producto p = new Producto(codigo, descripcion, categoria, stock, precio);
                    
                    adicionar(p);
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
    
    public void grabar(){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter("Productos.txt"));
            for (int i = 0; i < getTamaño(); i++) {
                pw.println(obtener(i).getCodigo()+","+
                        obtener(i).getDescripcion()+","+
                        obtener(i).getCategoria()+","+
                        obtener(i).getStock()+","+
                        obtener(i).getPrecio()+",");
            }
            pw.close();
            JOptionPane.showMessageDialog(null, "OPERACION EXITOSA");
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "SE PRODUJO UN ERROR","AVISO",JOptionPane.ERROR_MESSAGE);
        }
    }
}
