package Controlador;

import Modelo.AdminExamen;
import Modelo.Examen;
import Vista.pnlSolicitarExamen;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class CtrlExamen {

    private final pnlSolicitarExamen vista;

    public CtrlExamen(pnlSolicitarExamen vista) {
        this.vista = vista;

        vista.getBotonVolverAtras().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                vista.cerrarVentana();
            }
        });

        vista.getJButton2().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardar();
            }
        });
    }

    public void guardar() {
        String paciente = vista.getPaciente();
        String tipoEstudio = vista.getTipoEstudio();
        String fecha = vista.getFecha();
        String ayuno = vista.getAyuno();
        String indicaciones = vista.getIndicaciones();
        String motivo = vista.getMotivo();

        if (paciente.isEmpty() || tipoEstudio.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor llene los campos obligatorios: Paciente y Tipo de Estudio.");
            return;
        }

        Examen objExamen = new Examen(0, paciente, tipoEstudio, fecha, ayuno, indicaciones, motivo);
        AdminExamen admin = new AdminExamen();
        admin.guardarExamen(objExamen);
        JOptionPane.showMessageDialog(null, "Examen guardado exitosamente.");
        vista.limpiarCampos();
        vista.cerrarVentana();
    }

    public void cancelar() {
        vista.limpiarCampos();
        vista.cerrarVentana();
    }
}
