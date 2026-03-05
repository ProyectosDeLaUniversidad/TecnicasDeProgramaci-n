
package com.mycompany.actividad6.modelo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.JOptionPane;

public class ArrayCategorias {
    private ArrayList<Categoria> categorias;
    
    public ArrayCategorias() {
        this.categorias = new ArrayList<>();
        cargar();
    }
    
    
    public Categoria get(int index){
        return this.categorias.get(index);
    }
    
    public void adicionar (Categoria cat){
        this.categorias.add(cat);
    }
    
    public Categoria obtener(int posicion){
        return this.categorias.get(posicion);
    }
    
    public Categoria buscar(String nombre){
        for (int i = 0; i < categorias.size(); i++) {
            if (nombre.equals(categorias.get(i).getNombre())) {
                return categorias.get(i);
            }
        }
        return null;
    }    
    
    public int getTamaño(){
        return this.categorias.size();
    }
    
    public void cargar(){
        try{
            File archivo = new File("Categorias.txt");
            if (archivo.exists()) {
                BufferedReader br = new BufferedReader(new FileReader("Categorias.txt"));
                String linea;
                while((linea=br.readLine())!=null){
                    StringTokenizer st = new StringTokenizer(linea, ",");
                    int id = Integer.parseInt(st.nextToken().trim());
                    String nombre = st.nextToken().trim();
                    String descripcion = st.nextToken().trim();
                    String estado = st.nextToken().trim();
                    
                    Categoria a = new Categoria(id, nombre, descripcion, estado);
                    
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
            PrintWriter pw = new PrintWriter(new FileWriter("Categorias.txt"));
            for (int i = 0; i < getTamaño(); i++) {
                pw.println(obtener(i).getId()+","+
                        obtener(i).getNombre()+","+
                        obtener(i).getDescripcion()+","+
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

