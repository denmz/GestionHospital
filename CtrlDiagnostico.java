/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.AdminDiagnostico;
import Modelo.Diagnostico;
import Vista.pnlAgregarDiagnostico;
import javax.swing.JOptionPane;

public class CtrlDiagnostico {

    private final pnlAgregarDiagnostico vista;

    public CtrlDiagnostico(pnlAgregarDiagnostico vista) {
        this.vista = vista;
    }

    public void guardar() {
        String paciente = vista.getPaciente();
        String diagnostico = vista.getDiagnostico();
        String fecha = vista.getFecha();
        String notas = vista.getNotas();
        String estado = vista.getEstado();

        if (paciente.isEmpty() || diagnostico.isEmpty() || fecha.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Los campos Paciente, Diagnostico y Fecha son obligatorios.");
            return;
        }

        Diagnostico d = new Diagnostico(paciente, diagnostico, fecha, estado, notas);
        AdminDiagnostico admin = new AdminDiagnostico();
        if (admin.guardarDiagnostico(d)) {
            JOptionPane.showMessageDialog(null, "Diagnostico guardado correctamente.");
            vista.limpiarCampos();
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(null, "Error al guardar el diagnostico. Verifique la conexion.");
        }
    }
}
