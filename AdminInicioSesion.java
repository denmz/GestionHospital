/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author diana
 */
public class AdminInicioSesion {
    
 public boolean AutenticarUsuario(String nombre,String contraseña,String rol) {
        Conexion con = new Conexion();
        if (con.getConexion() == null){ 
            return false;
        }else{
            try {
                PreparedStatement st = con.crearPreparedStatement("SELECT * FROM pacientes WHERE nombre=? AND pass=? AND rol=?");

                st.setString(1, nombre);
                st.setString(2, contraseña);
                st.setString(3, rol);
                ResultSet rs = st.executeQuery();

                return rs.next();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
                return false;
            } finally {
                con.cerrarConexion();
            }
        }
    }
 
          
    public boolean AutenticarDoctor(String nombre,String contraseña) {
        Conexion con = new Conexion();
        if (con.getConexion() == null){ 
            return false;
        }
        try {
            PreparedStatement st = con.crearPreparedStatement("SELECT * FROM medicos WHERE nombre=? AND contraseña=?");

            st.setString(1, nombre);
            st.setString(2, contraseña);
            ResultSet rs = st.executeQuery();

        if (rs.next()) {
            return true; 
        } else {
            return false; 
        }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        } finally {
            con.cerrarConexion();
        }
    }
}
