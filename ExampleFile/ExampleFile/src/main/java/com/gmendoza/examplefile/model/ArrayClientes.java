/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gmendoza.examplefile.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.JOptionPane;

/**
 *
 * @author gmendoza
 */
public class ArrayClientes {

    private ArrayList<Cliente> clientes;

    public ArrayClientes() {

        clientes = new ArrayList<Cliente>();
        cargar();
    }

    /*Metodo que adiciona un objeto de tipo Cliente al ArrayList*/
    public void adicionar(Cliente e) {
        clientes.add(e);
    }

    public Cliente obtener(int pos) {
        return clientes.get(pos);
    }

    public Cliente buscar(int cod) {
        for (int i = 0; i < clientes.size(); i++) {
            if (cod == clientes.get(i).getCodigo()) {
                return clientes.get(i);
            }
        }
        return null;
    }

    public int getTamaño() {
        return clientes.size();
    }

    public void eliminar(Cliente e) {
        clientes.remove(e);
    }

    public void cargar() {
        try {
            File archivo = new File("Clientes.txt");
            if (archivo.exists()) {
                BufferedReader br = new BufferedReader(new FileReader("Clientes.txt"));

                String linea;

                while ((linea = br.readLine()) != null) {
                    StringTokenizer st = new StringTokenizer(linea, ",");
                    int cod = Integer.parseInt(st.nextToken().trim());
                    int eda = Integer.parseInt(st.nextToken().trim());
                    int gen = Integer.parseInt(st.nextToken().trim());
                    String nom = st.nextToken().trim();
                    String ape = st.nextToken().trim();
                    Cliente x = new Cliente(cod, eda, gen, nom, ape);
                    adicionar(x);
                }
                br.close();
            } else {
                JOptionPane.showMessageDialog(null, "El archivo de texto no existe");
            }
        } catch (Exception x) {
            JOptionPane.showMessageDialog(null, "Se produjo un Error " + x);
        }
    }

    public void grabar() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter("Clientes.txt"));
            for (int i = 0; i < getTamaño(); i++) {
                pw.println(obtener(i).getCodigo() + ","
                        + obtener(i).getNombres() + ","
                        + obtener(i).getApellidos() + ","
                        + obtener(i).getEdad() + ","
                        + obtener(i).getGenero());

            }
            pw.close();
            JOptionPane.showMessageDialog(null, "Operacion Exitosa");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Grabacion Exitosa", "Aviso", JOptionPane.ERROR_MESSAGE);
        }
    }
}
