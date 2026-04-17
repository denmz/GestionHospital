/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

public class AdminExamen {

    public void guardarExamen(Examen examen) {
        Conexion con = new Conexion();
        if (con.getConexion() == null) return;
        try {
            PreparedStatement misql = con.crearPreparedStatement(
                "INSERT INTO examen(paciente, tipoEstudio, fecha, ayuno, indicaciones, motivo) VALUES(?,?,?,?,?,?)");
            misql.setString(1, examen.getPaciente());
            misql.setString(2, examen.getTipoEstudio());
            misql.setString(3, examen.getFecha());
            misql.setString(4, examen.getAyuno());
            misql.setString(5, examen.getIndicaciones());
            misql.setString(6, examen.getMotivo());
            misql.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
    }

    public ArrayList<Examen> buscarPorPaciente(String paciente) {
        ArrayList<Examen> lista = new ArrayList<Examen>();
        Conexion con = new Conexion();
        if (con.getConexion() == null) return lista;
        try {
            PreparedStatement st = con.crearPreparedStatement(
                "SELECT * FROM examen WHERE paciente LIKE ?");
            st.setString(1, "%" + paciente + "%");
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                lista.add(new Examen(
                    rs.getInt("id"),
                    rs.getString("paciente"),
                    rs.getString("tipoEstudio"),
                    rs.getString("fecha"),
                    rs.getString("ayuno"),
                    rs.getString("indicaciones"),
                    rs.getString("motivo")
                ));
            }
            rs.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
        return lista;
    }
}
