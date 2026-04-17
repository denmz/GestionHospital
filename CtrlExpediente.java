/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.AdminCita;
import Modelo.AdminDiagnostico;
import Modelo.AdminExamen;
import Modelo.AdminReceta;
import Modelo.Cita;
import Modelo.Diagnostico;
import Modelo.Examen;
import Modelo.Receta;
import Vista.pnlVerExpediente;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class CtrlExpediente {

    private final pnlVerExpediente vista;

    public CtrlExpediente(pnlVerExpediente vista) {
        this.vista = vista;

        vista.getBotonVolverAtras().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                vista.cerrarVentana();
            }
        });

        vista.getVerListaPacientes().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                String paciente = vista.getVerListaPacientes().getSelectedValue();
                if (paciente != null && !paciente.isEmpty()) {
                    cargarExpediente(paciente);
                }
            }
        });
    }

    public void cargarPacientes() {
        AdminCita admin = new AdminCita();
        ArrayList<Cita> lista = admin.todasCitas();
        ArrayList<String> nombres = new ArrayList<String>();
        for (Cita c : lista) {
            String paciente = c.getPaciente();
            if (paciente != null && !paciente.trim().isEmpty() && !nombres.contains(paciente.trim())) {
                nombres.add(paciente.trim());
            }
        }
        vista.getVerListaPacientes().setListData(nombres.toArray(new String[0]));
    }

    public void cargarExpediente(String paciente) {
        try {
            String texto = "=== Expediente de: " + paciente + " ===\n\n";

            AdminCita adminCita = new AdminCita();
            ArrayList<Cita> citas = adminCita.todasCitas();
            texto = texto + "--- CITAS ---\n";
            boolean hayCitas = false;
            int i = 0;
            for (Cita c : citas) {
                if (paciente.equalsIgnoreCase(citas.get(i).getPaciente())) {
                    texto = texto + "Fecha: " + citas.get(i).getFecha()
                        + " | Hora: " + citas.get(i).getHora()
                        + " | Especialidad: " + citas.get(i).getEspecialidad()
                        + " | Doctor: " + citas.get(i).getDoctor()
                        + " | Estado: " + citas.get(i).getEstado() + "\n";
                    hayCitas = true;
                }
                i++;
            }
            if (!hayCitas) {
                texto = texto + "Sin citas registradas.\n";
            }

            AdminDiagnostico adminDiag = new AdminDiagnostico();
            ArrayList<Diagnostico> diagnosticos = adminDiag.buscarPorPaciente(paciente);
            texto = texto + "\n--- DIAGNOSTICOS ---\n";
            if (diagnosticos.isEmpty()) {
                texto = texto + "Sin diagnosticos registrados.\n";
            } else {
                int j = 0;
                for (Diagnostico d : diagnosticos) {
                    texto = texto + "Fecha: " + diagnosticos.get(j).getFecha()
                        + " | Diagnostico: " + diagnosticos.get(j).getDiagnostico()
                        + " | Estado: " + diagnosticos.get(j).getEstado()
                        + " | Notas: " + diagnosticos.get(j).getNotas() + "\n";
                    j++;
                }
            }

            AdminReceta adminRec = new AdminReceta();
            ArrayList<Receta> recetas = adminRec.buscarPorPaciente(paciente);
            texto = texto + "\n--- RECETAS ---\n";
            if (recetas.isEmpty()) {
                texto = texto + "Sin recetas registradas.\n";
            } else {
                int k = 0;
                for (Receta r : recetas) {
                    texto = texto + "Fecha: " + recetas.get(k).getFecha()
                        + " | Medicamento: " + recetas.get(k).getMedicamento()
                        + " | Dosis: " + recetas.get(k).getDosis()
                        + " | Frecuencia: " + recetas.get(k).getFrecuencia()
                        + " | Duracion: " + recetas.get(k).getDuracion()
                        + " | Indicaciones: " + recetas.get(k).getIndicaciones() + "\n";
                    k++;
                }
            }

            AdminExamen adminEx = new AdminExamen();
            ArrayList<Examen> examenes = adminEx.buscarPorPaciente(paciente);
            texto = texto + "\n--- EXAMENES ---\n";
            if (examenes.isEmpty()) {
                texto = texto + "Sin examenes registrados.\n";
            } else {
                int m = 0;
                for (Examen e : examenes) {
                    texto = texto + "Fecha: " + examenes.get(m).getFecha()
                        + " | Tipo: " + examenes.get(m).getTipoEstudio()
                        + " | Ayuno: " + examenes.get(m).getAyuno()
                        + " | Motivo: " + examenes.get(m).getMotivo()
                        + " | Indicaciones: " + examenes.get(m).getIndicaciones() + "\n";
                    m++;
                }
            }

            vista.getVerInformeExpediente().setText(texto);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
