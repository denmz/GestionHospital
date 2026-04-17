/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

/**
 *
 * @author diana
 */
public class AdminCita {

    public void CrearCita(Cita cita) {
        Conexion con = new Conexion();
        if (con.getConexion() == null) return;
        try {
            PreparedStatement misql = con.crearPreparedStatement("INSERT INTO cita(fecha,hora,especialidad,doctor,estado,paciente) VALUES(?,?,?,?,?,?)");
            misql.setString(1, cita.getFecha());
            misql.setString(2, cita.getHora());
            misql.setString(3, cita.getEspecialidad());
            misql.setString(4, cita.getDoctor());
            misql.setString(5, cita.getEstado());
            misql.setString(6, cita.getPaciente());
            misql.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
    }

    public ArrayList<Cita> todasCitas() {
        ArrayList<Cita> miListaCita = new ArrayList<Cita>();
        Conexion con = new Conexion();
        if (con.getConexion() == null) return miListaCita;
        try {
            Statement st = con.crearStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM cita");
            while (rs.next()) {
                miListaCita.add(new Cita(
                    rs.getInt("codigo"),
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    rs.getString("especialidad"),
                    rs.getString("doctor"),
                    rs.getString("estado"),
                    rs.getString("paciente")));
            }
            rs.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
        return miListaCita;
    }

    public ArrayList<Cita> buscarCitaEspecialidad(String especialidad, String estado) {
        ArrayList<Cita> miListaCita = new ArrayList<Cita>();
        Conexion con = new Conexion();
        if (con.getConexion() == null) return miListaCita;
        try {
            PreparedStatement st = con.crearPreparedStatement("SELECT * FROM cita WHERE especialidad like ? AND estado like ?");
            especialidad = '%' + especialidad + '%';
            estado = '%' + estado + '%';
            st.setString(1, especialidad);
            st.setString(2, estado);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                miListaCita.add(new Cita(
                    rs.getInt("codigo"),
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    rs.getString("especialidad"),
                    rs.getString("doctor"),
                    rs.getString("estado"),
                    rs.getString("paciente")));
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
        return miListaCita;
    }
    
    public ArrayList<Cita> buscarCitaPaciente(String especialidad, String estado) {
        ArrayList<Cita> miListaCita = new ArrayList<Cita>();
        Conexion con = new Conexion();
        if (con.getConexion() == null) return miListaCita;
        try {
            PreparedStatement st = con.crearPreparedStatement("SELECT * FROM cita WHERE paciente like ? AND estado like ?");
            especialidad = '%' + especialidad + '%';
            estado = '%' + estado + '%';
            st.setString(1, especialidad);
            st.setString(2, estado);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                miListaCita.add(new Cita(
                    rs.getInt("codigo"),
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    rs.getString("especialidad"),
                    rs.getString("doctor"),
                    rs.getString("estado"),
                    rs.getString("paciente")));
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
        return miListaCita;
    }


    public ArrayList<Cita> citasDisponibles(String estado) {
        ArrayList<Cita> miListaCita = new ArrayList<Cita>();
        Conexion con = new Conexion();
        if (con.getConexion() == null) return miListaCita;
        try {
            PreparedStatement st = con.crearPreparedStatement("SELECT * FROM cita WHERE estado like ?");
            estado = '%' + estado + '%';
            st.setString(1, estado);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                miListaCita.add(new Cita(
                    rs.getInt("codigo"),
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    rs.getString("especialidad"),
                    rs.getString("doctor"),
                    rs.getString("estado"),
                    rs.getString("paciente")));
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
        return miListaCita;
    }

    public boolean eliminarCita(int codigo) {
        Conexion con = new Conexion();
        if (con.getConexion() == null) return false;
        try {
            PreparedStatement st = con.crearPreparedStatement("DELETE FROM cita WHERE codigo= ?");
            st.setInt(1, codigo);
            st.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        } finally {
            con.cerrarConexion();
        }
    }

    public boolean modificarCita(Cita cita) {
        Conexion con = new Conexion();
        if (con.getConexion() == null) return false;
        try {
            PreparedStatement st = con.crearPreparedStatement(
                "UPDATE cita SET fecha=?, hora=?, especialidad=?, doctor=?, estado=?, paciente=? WHERE codigo=?");
            st.setString(1, cita.getFecha());
            st.setString(2, cita.getHora());
            st.setString(3, cita.getEspecialidad());
            st.setString(4, cita.getDoctor());
            st.setString(5, cita.getEstado());
            st.setString(6, cita.getPaciente());
            st.setInt(7, cita.getCodigo());
            st.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
            return false;
        } finally {
            con.cerrarConexion();
        }
    }

    public ArrayList<Cita> buscarCitaDoctor(String doctor, String estado) {
        ArrayList<Cita> miListaCita = new ArrayList<Cita>();
        Conexion con = new Conexion();
        if (con.getConexion() == null) return miListaCita;
        try {
            PreparedStatement st = con.crearPreparedStatement("SELECT * FROM cita WHERE doctor like ? AND estado like ?");
            doctor = '%' + doctor + '%';
            estado = '%' + estado + '%';
            st.setString(1, doctor);
            st.setString(2, estado);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                miListaCita.add(new Cita(
                    rs.getInt("codigo"),
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    rs.getString("especialidad"),
                    rs.getString("doctor"),
                    rs.getString("estado"),
                    rs.getString("paciente")));
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            con.cerrarConexion();
        }
        return miListaCita;
    }
}
