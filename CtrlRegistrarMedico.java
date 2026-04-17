/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.AdminMedico;
import Modelo.Medico;
import Vista.pnlRegistrarMedico;
import javax.swing.JOptionPane;

public class CtrlRegistrarMedico {

    private final pnlRegistrarMedico vista;

    public CtrlRegistrarMedico(pnlRegistrarMedico vista) {
        this.vista = vista;
    }

    public void guardar() {
        String nombre = vista.getNombre();
        String cedula = vista.getCedula();
        String especialidad = vista.getEspecialidad();
        String horario = vista.getHorario();
        String contraseña = vista.getContraseña();

        if (nombre.isEmpty() || nombre.equals("Nombre Completo")
                || cedula.isEmpty() || cedula.equals("Cedula Profesional")
                || "Seleccionar Especialidad".equals(especialidad)
                || "Seleccionar Horario".equals(horario)
                || contraseña.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor complete todos los campos.");
            return;
        }

        Medico m = new Medico(0, nombre, especialidad, cedula, horario, "activo", contraseña);
        AdminMedico dao = new AdminMedico();
        if (dao.insertar(m)) {
            JOptionPane.showMessageDialog(null, "Medico registrado exitosamente.");
            vista.limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(null, "Error al registrar el medico. Verifique la conexion.");
        }
    }
}
