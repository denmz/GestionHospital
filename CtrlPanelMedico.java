/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.AdminCita;
import Modelo.Cita;
import Vista.AgendaMedico;
import Vista.pnlAgregarDiagnostico;
import Vista.pnlNuevaReceta;
import Vista.pnlPanelMedico;
import Vista.pnlSolicitarExamen;
import Vista.pnlVerExpediente;
import java.util.ArrayList;

public class CtrlPanelMedico {

    private final pnlPanelMedico vista;
    private String nombreDoctor;
    private ArrayList<Cita> colaPacientes;
    private int indicePaciente;

    public CtrlPanelMedico(pnlPanelMedico vista) {
        this.vista = vista;
        this.colaPacientes = new ArrayList<Cita>();
        this.indicePaciente = 0;
        actualizarContadores();
    }

    public void setNombreDoctor(String nombre) {
        this.nombreDoctor = nombre;
        cargarColaPacientes();
    }

    private void cargarColaPacientes() {
        AdminCita admin = new AdminCita();
        colaPacientes = admin.buscarCitaDoctor(nombreDoctor, "ocupado");
        indicePaciente = 0;
        mostrarPacienteActual();
    }

    private void mostrarPacienteActual() {
        if (colaPacientes == null || colaPacientes.isEmpty() || indicePaciente >= colaPacientes.size()) {
            vista.getLabelPacienteActual().setText("Sin pacientes pendientes");
        } else {
            Cita c = colaPacientes.get(indicePaciente);
            vista.getLabelPacienteActual().setText("Paciente: " + c.getPaciente());
        }
    }

    public void atender() {
        if (colaPacientes == null || colaPacientes.isEmpty() || indicePaciente >= colaPacientes.size()) {
            javax.swing.JOptionPane.showMessageDialog(null, "No hay pacientes pendientes.");
            return;
        }
        Cita c = colaPacientes.get(indicePaciente);
        c.setEstado("atendida");
        AdminCita admin = new AdminCita();
        admin.modificarCita(c);
        javax.swing.JOptionPane.showMessageDialog(null, "Paciente " + c.getPaciente() + " marcado como atendido.");
        indicePaciente++;
        mostrarPacienteActual();
        actualizarContadores();
    }

    public void noAsistio() {
        if (colaPacientes == null || colaPacientes.isEmpty() || indicePaciente >= colaPacientes.size()) {
            javax.swing.JOptionPane.showMessageDialog(null, "No hay pacientes pendientes.");
            return;
        }
        Cita c = colaPacientes.get(indicePaciente);
        c.setEstado("no asistida");
        c.setPaciente(" ");
        AdminCita admin = new AdminCita();
        admin.modificarCita(c);
        javax.swing.JOptionPane.showMessageDialog(null, "Cita marcada como no asistida. El paciente debera reagendar.");
        indicePaciente++;
        mostrarPacienteActual();
        actualizarContadores();
    }

    public void actualizarContadores() {
        AdminCita admin = new AdminCita();
        ArrayList<Cita> pendientes = admin.citasDisponibles("disponible");
        ArrayList<Cita> atendidas  = admin.citasDisponibles("atendida");
        vista.getContadorPendientes().setText("Pendientes: " + pendientes.size());
        vista.getContadorAtendidas().setText("Atendidas: " + atendidas.size());
        if (nombreDoctor != null && !nombreDoctor.isEmpty()) {
            cargarColaPacientes();
        }
    }

    public void nuevoDiagnostico() {
        pnlAgregarDiagnostico ventana = new pnlAgregarDiagnostico();
        ventana.setLocationRelativeTo(vista);
        ventana.setVisible(true);
    }

    public void solicitarExamen() {
        vista.abrirVentana(new pnlSolicitarExamen(), "Solicitar Examen");
    }

    public void nuevaReceta() {
        vista.abrirVentana(new pnlNuevaReceta(), "Nueva Receta Medica");
    }

    public void verExpediente() {
        pnlVerExpediente exp = new pnlVerExpediente();
        exp.cargarPacientes();
        vista.abrirVentana(exp, "Expediente del Paciente");
    }

    public void verAgenda() {
       
        Cita cita = new Cita();
        AdminCita modA = new AdminCita();
        AgendaMedico agenda = new AgendaMedico();
        CtrlAgendaMedico ctrlAgenda = new CtrlAgendaMedico(cita, modA, agenda);
        agenda.txtDoctorBuscar.setText(nombreDoctor);
        ctrlAgenda.inicio();
    }
}
