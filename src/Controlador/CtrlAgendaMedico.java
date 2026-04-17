/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.AdminCita;
import Modelo.Cita;
import Vista.AgendaMedico;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author diana
 */
public class CtrlAgendaMedico implements ActionListener, MouseListener {

    private final Cita modelo;
    private final AdminCita consultas;
    private final AgendaMedico vista;

    public CtrlAgendaMedico(Cita modelo, AdminCita consultas, AgendaMedico vista) {
        this.modelo = modelo;
        this.consultas = consultas;
        this.vista = vista;
        this.vista.btnSalir.addActionListener(this);
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.jtCitas.addMouseListener(this);
    }

    public void inicio() {
        vista.setTitle("Gestion de Citas");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
        cargarDatos();
    }

    public void limpiar() {

        vista.txtCodigo.setText("");
        vista.txtFecha.setText("");
        vista.txtHora.setText("");
        vista.txtEspecialidad.setText("");
        vista.txtDoctorBuscar.setText("");
        vista.txtDoctor.setText("");
        vista.txtPaciente.setText("");
    }

    public void cargarDatos() {
        DefaultTableModel model = (DefaultTableModel) vista.jtCitas.getModel();
        model.setNumRows(0);
        String doctor = vista.txtDoctorBuscar.getText().trim();
        String estado = "ocupado";
        AdminCita adcita = new AdminCita();
        ArrayList<Cita> miListaCita;
        if (!doctor.isEmpty()) {
            miListaCita = adcita.buscarCitaDoctor(doctor, estado);
        } else {
            miListaCita = adcita.todasCitas();
        }
        String dato[] = new String[6];
        int i = 0;
        for (Cita cita : miListaCita) {
            dato[0] = String.valueOf(miListaCita.get(i).getCodigo());
            dato[1] = miListaCita.get(i).getFecha();
            dato[2] = miListaCita.get(i).getHora();
            dato[3] = miListaCita.get(i).getEspecialidad();
            dato[4] = miListaCita.get(i).getDoctor();
            dato[5] = miListaCita.get(i).getPaciente();
            i++;
            model.addRow(dato);//añadimos los datos a la lista
        }
        vista.jtCitas.setModel(model);//le pasamos los datos de la lista a la tabla
    }

    public void actionPerformed(ActionEvent e) {
        // boton agregar
        if (e.getSource() == vista.btnAgregar) {
            try {
                AdminCita datos = new AdminCita();
                Cita cita = new Cita();
                cita.setFecha(vista.txtFecha.getText());
                cita.setHora(vista.txtHora.getText());
                cita.setEspecialidad(vista.txtEspecialidad.getText());
                cita.setDoctor(vista.txtDoctor.getText());
                cita.setEstado("ocupado");
                cita.setPaciente(vista.txtPaciente.getText());
                datos.CrearCita(cita);
                limpiar();
                cargarDatos();
                JOptionPane.showMessageDialog(null, "Cita agendada con exito!");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null, "Error, verifique los datos ingresados");
            }
        }
        // boton modificar
        if (e.getSource() == vista.btnModificar) {
            String codigoTxt = vista.txtCodigo.getText().trim();

            if (codigoTxt.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Seleccione una cita");
                return;
            }

            modelo.setCodigo(Integer.parseInt(vista.txtCodigo.getText()));
            modelo.setFecha(vista.txtFecha.getText());
            modelo.setHora(vista.txtHora.getText());
            modelo.setEspecialidad(vista.txtEspecialidad.getText());
            modelo.setDoctor(vista.txtDoctor.getText());
            modelo.setEstado("ocupado");
            modelo.setPaciente(vista.txtPaciente.getText());

            if (consultas.modificarCita(modelo)) {
                JOptionPane.showMessageDialog(null, "Cita modificada");
                cargarDatos();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar");
                limpiar();
            }
        }
        //boton eliminar
        if (e.getSource() == vista.btnEliminar) {
            String codigoEliminar = vista.txtCodigo.getText().trim();
            if (codigoEliminar.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Seleccione una cita");
                return;
            }
            int codigo;
            try {
                codigo = Integer.parseInt(codigoEliminar);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Codigo invalido");
                return;
            }
            modelo.setCodigo(codigo);
            if (consultas.eliminarCita(codigo)) {
                JOptionPane.showMessageDialog(null, "Registro eliminado");
                cargarDatos();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar");
                limpiar();
            }
        }

      
        if (e.getSource() == vista.btnSalir) {

            vista.dispose();
        }

        if (e.getSource() == vista.btnLimpiar) {
            limpiar();
        }
    }

    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == vista.jtCitas) {
            int filaseleccionada;
            try {
                filaseleccionada = vista.jtCitas.getSelectedRow();
                if (filaseleccionada == -1) {
                    JOptionPane.showMessageDialog(null, "No se ha seleccionado ninguna fila");
                } else {
                    //capturamos los datos de los campos
                    String codigo = String.valueOf(vista.jtCitas.getValueAt(filaseleccionada, 0));
                    String fecha = (String) vista.jtCitas.getValueAt(filaseleccionada, 1);
                    String hora = (String) vista.jtCitas.getValueAt(filaseleccionada, 2);
                    String especialidad = (String) vista.jtCitas.getValueAt(filaseleccionada, 3);
                    String doctor = (String) vista.jtCitas.getValueAt(filaseleccionada, 4);
                    String paciente = (String) vista.jtCitas.getValueAt(filaseleccionada, 5);
                    //llenamos los campos del frm con los datos de la fila seleccionada
                    vista.txtCodigo.setText(codigo);
                    vista.txtFecha.setText(fecha);
                    vista.txtHora.setText(hora);
                    vista.txtEspecialidad.setText(especialidad);
                    vista.txtDoctor.setText(doctor);
                    vista.txtPaciente.setText(paciente);
                }
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
    //Para utilizar el mouse clicked en la tabla se deben colocar estos metodos obligatorios de mouse event

    public void mousePressed(MouseEvent e) {
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }

}
