
package com.mycompany.datos;

import com.mycompany.conexion.Conexion;
import com.mycompany.datos.interfaz.CrudSimpleInterface;
import com.mycompany.modelo.Vendedor;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


public class VendedorDAO implements CrudSimpleInterface<Vendedor>{
    
    private final Conexion CON;
    private PreparedStatement ps;
    private ResultSet rs;
    private boolean resp;
    
    public VendedorDAO() {
        CON = Conexion.getInstancia();
    }  
    
    @Override
    public List<Vendedor> listar(String texto) {
        List<Vendedor> registro = new ArrayList();
        try{
            ps = CON.conectar().prepareStatement("select * from vendedores where nombres like ?");
            ps.setString(1,"%"+texto+"%");
            rs = ps.executeQuery();
            while(rs.next()){
                registro.add(new Vendedor(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4)));
            }
            ps.close();
            rs.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        finally{
            ps = null;
            rs = null;
            CON.desconectar();
        }
        return registro;
    }
    
    @Override
    public boolean insertar(Vendedor obj) {
        resp = false;
        try{
            ps = CON.conectar().prepareStatement("insert into vendedores (documento_vendedor, nombres, apellidos, ciudad)"
            + "values (?,?,?,?)");
            ps.setInt(1, obj.getId());
            ps.setString(2,obj.getNombre());
            ps.setString(3,obj.getApellido());
            ps.setString(4,obj.getCiudad());
            if (ps.executeUpdate()>0) {
                resp = true;
            }
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        finally{
            ps = null;
            CON.desconectar();
        }
        return resp;
    }

    @Override
    public boolean actualizar(Vendedor obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int total() {
        int totalRegistros = 0;
        try {
            ps = CON.conectar().prepareStatement("SELECT COUNT(documento_vendedor) FROM vendedores");
            rs = ps.executeQuery();
            while (rs.next()) {
                totalRegistros = rs.getInt("COUNT(documento_vendedor)");
            }
            ps.close();
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            ps = null;rs = null;CON.desconectar();
        }
        return totalRegistros;
    }

    @Override
    public boolean existe(String texto) {
        resp = false;
        try {
            ps=CON.conectar().prepareStatement("SELECT nombres FROM categoria WHERE nombres=?");
            ps.setString(1, texto);rs=ps.executeQuery();
            rs.last();
            if (rs.getRow() > 0) {
                resp = true;
            }
            ps.close();
            rs.close();
        } 
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } 
        finally {
            ps = null;
            rs = null;
            CON.desconectar();
        }return resp;
    }

    
}
