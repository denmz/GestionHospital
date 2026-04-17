/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.*;
import javax.swing.JOptionPane;

public class AdminPaciente {

    public boolean registrarPaciente(Paciente p) {
        Conexion con = new Conexion();
        if (con.getConexion() == null) {
            return false;
        }
        try {
            PreparedStatement ps = con.crearPreparedStatement(
                    "INSERT INTO pacientes (id, nombre, pass, rol, correo) VALUES (?, ?, ?, ?, ?)");
            ps.setString(1, p.getId());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getPass());
            ps.setString(4, p.getRol());
            ps.setString(5, p.getCorreo());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        } finally {
            con.cerrarConexion();
        }
    }
}
