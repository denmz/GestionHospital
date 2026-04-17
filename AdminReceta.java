/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

public class AdminReceta {

    public void guardarReceta(Receta receta) {
        Conexion con = new Conexion();
        if (con.getConexion() == null) {
            return;
        }
        try {
            PreparedStatement misql = con.crearPreparedStatement(
                    "INSERT INTO receta(paciente, fecha, medicamento, dosis, frecuencia, presentacion, duracion, indicaciones) VALUES(?,?,?,?,?,?,?,?)");
            misql.setString(1, receta.getPaciente());
            misql.setString(2, receta.getFecha());
            misql.setString(3, receta.getMedicamento());
            misql.setString(4, receta.getDosis());
            misql.setString(5, receta.getFrecuencia());
            misql.setString(6, receta.getPresentacion());
            misql.setString(7, receta.getDuracion());
            misql.setString(8, receta.getIndicaciones());
            misql.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
    }

    public ArrayList<Receta> buscarPorPaciente(String paciente) {
        ArrayList<Receta> lista = new ArrayList<>();
        Conexion con = new Conexion();
        if (con.getConexion() == null) {
            return lista;
        }
        try {
            PreparedStatement st = con.crearPreparedStatement(
                    "SELECT * FROM receta WHERE paciente LIKE ?");
            st.setString(1, "%" + paciente + "%");
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Receta(
                            rs.getInt("id"),
                            rs.getString("paciente"),
                            rs.getString("fecha"),
                            rs.getString("medicamento"),
                            rs.getString("dosis"),
                            rs.getString("frecuencia"),
                            rs.getString("presentacion"),
                            rs.getString("duracion"),
                            rs.getString("indicaciones")
                    ));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
        return lista;
    }
}
