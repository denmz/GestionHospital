/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

public class AdminDiagnostico {

    public boolean guardarDiagnostico(Diagnostico diagnostico) {
        Conexion con = new Conexion();
        if (con.getConexion() == null) return false;
        try {
            PreparedStatement misql = con.crearPreparedStatement(
                "INSERT INTO diagnostico(paciente, fecha, diagnostico, estado, notas) VALUES(?,?,?,?,?)");
            misql.setString(1, diagnostico.getPaciente());
            misql.setString(2, diagnostico.getFecha());
            misql.setString(3, diagnostico.getDiagnostico());
            misql.setString(4, diagnostico.getEstado());
            misql.setString(5, diagnostico.getNotas());
            misql.executeUpdate();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        } finally {
            con.cerrarConexion();
        }
    }

    public ArrayList<Diagnostico> buscarPorPaciente(String paciente) {
        ArrayList<Diagnostico> lista = new ArrayList<Diagnostico>();
        Conexion con = new Conexion();
        if (con.getConexion() == null) return lista;
        try {
            PreparedStatement st = con.crearPreparedStatement(
                "SELECT * FROM diagnostico WHERE paciente LIKE ?");
            st.setString(1, "%" + paciente + "%");
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                lista.add(new Diagnostico(
                    rs.getInt("id"),
                    rs.getString("paciente"),
                    rs.getString("fecha"),
                    rs.getString("diagnostico"),
                    rs.getString("estado"),
                    rs.getString("notas")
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
