
package Modelo;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AdminMedico {

    public boolean insertar(Medico m) {
        Conexion conexion = new Conexion();
        if (conexion.getConexion() == null) return false;
        String sql = "INSERT INTO medicos (nombre, especialidad, cedula, horario, estado, contraseña) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = conexion.crearPreparedStatement(sql);
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getEspecialidad());
            ps.setString(3, m.getCedula());
            ps.setString(4, m.getHorario());
            ps.setString(5, m.getEstado());
            ps.setString(6, m.getContraseña());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        } finally {
            conexion.cerrarConexion();
        }
    }

    public ArrayList<Medico> listarTodos() {
        ArrayList<Medico> lista = new ArrayList<Medico>();
        Conexion conexion = new Conexion();
        if (conexion.getConexion() == null) return lista;
        String sql = "SELECT codigo AS codigo, nombre, especialidad, cedula, horario, estado, contraseña FROM medicos";
        try {
            Statement st = conexion.crearStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Medico(
                    rs.getInt("codigo"),
                    rs.getString("nombre"),
                    rs.getString("especialidad"),
                    rs.getString("cedula"),
                    rs.getString("horario"),
                    rs.getString("estado"),
                    rs.getString("contraseña")
                ));
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            conexion.cerrarConexion();
        }
        return lista;
    }

    public boolean actualizar(Medico m) {
        Conexion conexion = new Conexion();
        if (conexion.getConexion() == null) return false;
        String sql = "UPDATE medicos SET nombre=?, especialidad=?, cedula=?, horario=?, estado=?, contraseña=? WHERE codigo=?";
        try {
            PreparedStatement ps = conexion.crearPreparedStatement(sql);
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getEspecialidad());
            ps.setString(3, m.getCedula());
            ps.setString(4, m.getHorario());
            ps.setString(5, m.getEstado());
            ps.setString(6, m.getContraseña());
            ps.setInt(7, m.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        } finally {
            conexion.cerrarConexion();
        }
    }

    public boolean eliminar(int id) {
        Conexion conexion = new Conexion();
        if (conexion.getConexion() == null) return false;
        String sql = "DELETE FROM medicos WHERE codigo=?";
        try {
            PreparedStatement ps = conexion.crearPreparedStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        } finally {
            conexion.cerrarConexion();
        }
    }

    public ArrayList<Object[]> listarReporteTodos() {
        ArrayList<Object[]> lista = new ArrayList<Object[]>();
        Conexion conexion = new Conexion();
        if (conexion.getConexion() == null) return lista;
        String sql = "SELECT doctor AS medico, especialidad, " +
                     "SUM(CASE WHEN estado='atendida' THEN 1 ELSE 0 END) AS atendidas, " +
                     "SUM(CASE WHEN estado='cancelada' THEN 1 ELSE 0 END) AS canceladas, " +
                     "SUM(CASE WHEN estado='no asistida' THEN 1 ELSE 0 END) AS no_asistidas, " +
                     "COUNT(*) AS total " +
                     "FROM cita GROUP BY doctor, especialidad";
        try {
            Statement st = conexion.crearStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                int atendidas = rs.getInt("atendidas");
                int canceladas = rs.getInt("canceladas");
                int noAsistidas = rs.getInt("no_asistidas");
                int total = rs.getInt("total");
                double tasa = total > 0 ? (atendidas * 100.0 / total) : 0;
                lista.add(new Object[]{
                    rs.getString("medico"),
                    rs.getString("especialidad"),
                    atendidas,
                    canceladas,
                    noAsistidas,
                    (int) tasa + "%"
                });
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            conexion.cerrarConexion();
        }
        return lista;
    }

    public ArrayList<Object[]> listarReporte(String fechaInicio, String fechaFin) {
        ArrayList<Object[]> lista = new ArrayList<Object[]>();
        Conexion conexion = new Conexion();
        if (conexion.getConexion() == null) return lista;
        String sql = "SELECT doctor AS medico, especialidad, " +
                     "SUM(CASE WHEN estado='atendida' THEN 1 ELSE 0 END) AS atendidas, " +
                     "SUM(CASE WHEN estado='cancelada' THEN 1 ELSE 0 END) AS canceladas, " +
                     "SUM(CASE WHEN estado='no asistida' THEN 1 ELSE 0 END) AS no_asistidas, " +
                     "COUNT(*) AS total " +
                     "FROM cita WHERE fecha BETWEEN ? AND ? GROUP BY doctor, especialidad";
        try {
            PreparedStatement ps = conexion.crearPreparedStatement(sql);
            ps.setString(1, fechaInicio);
            ps.setString(2, fechaFin);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int atendidas = rs.getInt("atendidas");
                int canceladas = rs.getInt("canceladas");
                int noAsistidas = rs.getInt("no_asistidas");
                int total = rs.getInt("total");
                double tasa = total > 0 ? (atendidas * 100.0 / total) : 0;
                lista.add(new Object[]{
                    rs.getString("medico"),
                    rs.getString("especialidad"),
                    atendidas,
                    canceladas,
                    noAsistidas,
                    (int) tasa + "%"
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            conexion.cerrarConexion();
        }
        return lista;
    }
}
