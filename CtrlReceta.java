/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.AdminReceta;
import Modelo.Receta;
import Vista.pnlNuevaReceta;
import javax.swing.JOptionPane;

public class CtrlReceta {

    private final pnlNuevaReceta vista;

    public CtrlReceta(pnlNuevaReceta vista) {
        this.vista = vista;
    }

    public void guardar() {
        String paciente = vista.getNombreDelPaciente();
        String fecha = vista.getFecha();
        String medicamento = vista.getMedicamento();
        String dosis = vista.getDosis();
        String frecuencia = vista.getFrecuencia();
        String presentacion = vista.getPresentacion();
        String duracion = vista.getDuracion();
        String indicaciones = vista.getIndicaciones();

        if (medicamento.isEmpty() || medicamento.equals("Nombre del medicamento")) {
            JOptionPane.showMessageDialog(null, "Por favor ingrese el nombre del medicamento.");
            return;
        }

        Receta objReceta = new Receta(0, paciente, fecha, medicamento, dosis, frecuencia, presentacion, duracion, indicaciones);
        AdminReceta admin = new AdminReceta();
        admin.guardarReceta(objReceta);
        JOptionPane.showMessageDialog(null, "Receta guardada exitosamente.");
        vista.limpiarCampos();
        vista.cerrarVentana();
    }

    public void volverAtras() {
        String medicamento = vista.getMedicamento();
        if (!medicamento.isEmpty() && !medicamento.equals("Nombre del medicamento")) {
            int resp = JOptionPane.showConfirmDialog(null,
                "Desea guardar la receta antes de salir?", "Guardar Receta",
                JOptionPane.YES_NO_OPTION);
            if (resp == JOptionPane.YES_OPTION) {
                guardar();
                return;
            }
        }
        vista.limpiarCampos();
        vista.cerrarVentana();
    }
}
