
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */package Controlador;

import Modelo.AdminMedico;
import Modelo.Medico;
import Vista.pnlEditarMedico;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CtrlEditarMedico {

    private final pnlEditarMedico vista;

    public CtrlEditarMedico(pnlEditarMedico vista) {
        this.vista = vista;
    }

    public void cargarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) vista.getTabla().getModel();
        modelo.setRowCount(0);
        AdminMedico dao = new AdminMedico();
        ArrayList<Medico> lista = dao.listarTodos();
        String dato[] = new String[7];
        int i = 0;
        for (Medico m : lista) {
            dato[0] = String.valueOf(lista.get(i).getId());
            dato[1] = lista.get(i).getNombre();
            dato[2] = lista.get(i).getEspecialidad();
            dato[3] = lista.get(i).getCedula();
            dato[4] = lista.get(i).getHorario();
            dato[5] = lista.get(i).getEstado();
            dato[6] = lista.get(i).getContraseña();
            i++;
            modelo.addRow(dato);
        }
    }

    public void actualizar() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(null, "Seleccione un medico de la tabla para guardar cambios.");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) vista.getTabla().getModel();
        try {
            int id = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
            String nombre = modelo.getValueAt(fila, 1).toString();
            String especialidad = modelo.getValueAt(fila, 2).toString();
            String cedula = modelo.getValueAt(fila, 3).toString();
            String horario = modelo.getValueAt(fila, 4).toString();
            String estado = modelo.getValueAt(fila, 5).toString();
            String contraseña = modelo.getValueAt(fila, 6).toString();
            Medico m = new Medico(id, nombre, especialidad, cedula, horario, estado, contraseña);
            AdminMedico dao = new AdminMedico();
            if (dao.actualizar(m)) {
                JOptionPane.showMessageDialog(null, "Medico actualizado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al actualizar. Verifique la conexion.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al leer los datos de la tabla: " + ex.getMessage());
        }
    }

    public void editar() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(null, "Seleccione un medico de la tabla para editar.");
            return;
        }
        JOptionPane.showMessageDialog(null, "Puede editar los campos directamente en la tabla.\nCuando termine, presione Guardar.");
    }

    public void eliminar() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(null, "Seleccione un medico de la tabla para eliminar.");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) vista.getTabla().getModel();
        String nombre = modelo.getValueAt(fila, 1).toString();
        int confirm = JOptionPane.showConfirmDialog(null,
            "Esta seguro de eliminar al medico \"" + nombre + "\"?",
            "Confirmar eliminacion",
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
            AdminMedico dao = new AdminMedico();
            if (dao.eliminar(id)) {
                modelo.removeRow(fila);
                JOptionPane.showMessageDialog(null, "Medico eliminado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar. Verifique la conexion.");
            }
        }
    }
}
