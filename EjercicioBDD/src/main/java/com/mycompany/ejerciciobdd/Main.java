
package com.mycompany.ejerciciobdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    public static void main(String[] args) {
        try{
            int documento;
            String nombres, apellidos, ciudad;
            
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/concesionario";
            
            Connection conexion = DriverManager.getConnection(url, "root", "root");
            String sentencia = "Select * from vendedores";
            Statement consulta = conexion.createStatement();
            ResultSet resultado = consulta.executeQuery(sentencia);
            while(resultado.next()){
                documento = resultado.getInt("documento_vendedor");
                nombres = resultado.getString("nombres");
                apellidos = resultado.getString("apellidos");
                ciudad = resultado.getString("ciudad");
                
                System.out.println("Listado de Venderores");
                System.out.println("Documento: " + documento
                        + " Nombres: " + nombres
                        + " Apellidos: " + apellidos
                        + " Ciudad: " + ciudad);

            }
            conexion.close();
        } 
        catch (ClassNotFoundException ex) {
            System.out.println("No fue posible cargar el driver");
        } catch (SQLException ex) {
            System.out.println("Hubo un error para acceder a la base de datos"+ex.getMessage());
        }
        
    }
    
}
