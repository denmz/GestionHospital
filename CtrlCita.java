/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import Modelo.AdminCita;
import Modelo.Cita;
import Vista.AgendarPaciente;
import Vista.pnlVerExpediente;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
/**
 *
 * @author diana
 */
public class CtrlCita implements ActionListener, MouseListener {
    private final Cita modelo;
    private final AdminCita consultas;
    private final AgendarPaciente vista;

    public CtrlCita(Cita modelo, AdminCita consultas, AgendarPaciente vista) {
        this.modelo = modelo;
        this.consultas = consultas;
        this.vista = vista;
        this.vista.btnSalir.addActionListener(this);
        this.vista.btnFiltrar.addActionListener(this);
        this.vista.btnAgendar.addActionListener(this);
        this.vista.jtCitas.addMouseListener(this);
        this.vista.jtMisCitas.addMouseListener(this);
        this.vista.btnCargarMisCitas.addActionListener(this);
        this.vista.btnCancelarCita.addActionListener(this);
        this.vista.btnReprogramar.addActionListener(this);
        this.vista.btnVerExpediente.addActionListener(this);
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
       vista.txtEspecialidadselect.setText("");
       vista.txtDoctor.setText("");
       vista.txtPaciente.setText("");
    }
    
    public void cargarDatos() {
        DefaultTableModel model = (DefaultTableModel) vista.jtCitas.getModel();
        model.setNumRows(0);
        String especialidad=vista.txtEspecialidad.getText().trim();
        String estado="disponible";
        AdminCita adcita = new AdminCita();
        ArrayList<Cita> miListaCita;
        if(especialidad.isEmpty()){
            miListaCita = adcita.citasDisponibles(estado);
        }else{
            miListaCita = adcita.buscarCitaEspecialidad(especialidad,estado);
        }
        String dato[] = new String[5];
        int i = 0;
        for (Cita cita : miListaCita) {
            dato[0] = String.valueOf(miListaCita.get(i).getCodigo());
            dato[1] = miListaCita.get(i).getFecha();
            dato[2] = miListaCita.get(i).getHora();
            dato[3] = miListaCita.get(i).getEspecialidad();
            dato[4] = miListaCita.get(i).getDoctor();
            i++;
            model.addRow(dato);//añadimos los datos a la lista
        }
        vista.jtCitas.setModel(model);//le pasamos los datos de la lista a la tabla
    }
    
    public void cargarMisCitas() {
        
        DefaultTableModel model = (DefaultTableModel) vista.jtMisCitas.getModel();
        model.setNumRows(0);
        String paciente=vista.txtPaciente.getText().trim();
        String estado="ocupado";
        AdminCita adcita = new AdminCita();
        ArrayList<Cita> miListaCita;
        if(!paciente.isEmpty()){
            miListaCita = adcita.buscarCitaPaciente(paciente,estado);
            String dato[] = new String[5];
            int i = 0;
            for (Cita cita : miListaCita) {
                dato[0] = String.valueOf(miListaCita.get(i).getCodigo());
                dato[1] = miListaCita.get(i).getFecha();
                dato[2] = miListaCita.get(i).getHora();
                dato[3] = miListaCita.get(i).getEspecialidad();
                dato[4] = miListaCita.get(i).getDoctor();
                i++;
                model.addRow(dato);
        }
        vista.jtMisCitas.setModel(model);
        }
        
      
    }
    
    public void cancelarCita() {
        int fila = vista.jtMisCitas.getSelectedRow();
        if (fila < 0){
            JOptionPane.showMessageDialog(null, "Seleccione una cita de la tabla Mis Citas Agendadas."); 
            return;
        }
        
        try {
            int codigo = Integer.parseInt(String.valueOf(vista.jtMisCitas.getValueAt(fila, 0)).trim());
            AdminCita admin = new AdminCita();
            ArrayList<Cita>todas = admin.todasCitas();
            Cita citaOriginal = null;
            for (Cita c : todas) {
                if (c.getCodigo() == codigo) { citaOriginal = c; break; }
            }
            if (citaOriginal == null) {
                JOptionPane.showMessageDialog(null, "No se encontro la cita."); 
                return;
            }
            citaOriginal.setEstado("disponible");
            citaOriginal.setPaciente(" ");
            admin.modificarCita(citaOriginal);
            JOptionPane.showMessageDialog(null, "Cita cancelada. El horario quedo disponible."); 
            cargarMisCitas();
            cargarDatos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage()); 
        }
    }
    
    public void reprogramarCita() {
      int fila = vista.jtMisCitas.getSelectedRow();
      if (fila < 0) {
          JOptionPane.showMessageDialog(null, "Seleccione una cita a reprogramar.");
          return;
        }
        try {
            int codigo = Integer.parseInt(String.valueOf(vista.jtMisCitas.getValueAt(fila, 0)));
            AdminCita admin = new AdminCita();
            ArrayList<Cita> todas = admin.todasCitas();
            Cita citaOriginal = null;
            for (Cita c : todas) {
                if (c.getCodigo() == codigo) { citaOriginal = c; break; }
            }
            if (citaOriginal == null) {
                JOptionPane.showMessageDialog(null, "No se encontro la cita.");
                return;
            }
            citaOriginal.setEstado("disponible");
            citaOriginal.setPaciente("");
            admin.modificarCita(citaOriginal);
            JOptionPane.showMessageDialog(null, "Cita liberada. Elija una nueva cita de la lista de disponibles.");
            cargarMisCitas();
            cargarDatos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }  
    
    public void verExpedientePaciente() {
        String paciente = vista.txtPaciente.getText().trim();
        if (paciente.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese su nombre primero.");
            return;
        }
        pnlVerExpediente exp = new pnlVerExpediente();
        exp.cargarExpedientePaciente(paciente);
        javax.swing.JFrame ventana = new javax.swing.JFrame("Mi Expediente");
        ventana.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        ventana.getContentPane().add(exp);
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnAgendar) {//boton Agendar
            try {
                int codigo= Integer.parseInt(vista.txtCodigo.getText());
                String fecha = vista.txtFecha.getText();
                String hora = vista.txtHora.getText();
                String especialidad = vista.txtEspecialidadselect.getText();
                String doctor = vista.txtDoctor.getText();
                String estado = "ocupado";
                String paciente = vista.txtPaciente.getText();

                if (vista.txtPaciente.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Coloque el nombre del paciente");

                }else{
                    Cita cita = new Cita(codigo,fecha,hora,especialidad,doctor,estado,paciente);
                    AdminCita datos = new AdminCita();
                    datos.modificarCita(cita);
                    limpiar();
                    cargarDatos();
                    JOptionPane.showMessageDialog(null, "Cita agendada con exito!");

                }
            } catch (NumberFormatException ex) {
                
                JOptionPane.showMessageDialog(null, "Error, verifique los datos ingresados");
            }
         }
         if (e.getSource() == vista.btnFiltrar) {
             cargarDatos();
         }
         
         if (e.getSource() == vista.btnSalir) {
    
            vista.dispose();
         }
         
         if (e.getSource() == vista.btnCargarMisCitas) {
    
            cargarMisCitas();
         }
         
         if (e.getSource() == vista.btnCancelarCita) {
    
            cancelarCita();
         }
         
         if (e.getSource() == vista.btnReprogramar) {
    
            reprogramarCita();
         }
         
        if (e.getSource() == vista.btnVerExpediente) {
            verExpedientePaciente();
        } 
    }
    
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == vista.jtCitas) {
            int filaseleccionada;
        try {
            filaseleccionada = vista.jtCitas.getSelectedRow();
            if (filaseleccionada == -1) {
                JOptionPane.showMessageDialog(null, "No se ha seleccionado ninguna fila");
            } else { //capturamos los datos de los campos
                String codigo = String.valueOf(vista.jtCitas.getValueAt(filaseleccionada, 0));
                String fecha = (String) vista.jtCitas.getValueAt(filaseleccionada, 1);
                String hora = (String) vista.jtCitas.getValueAt(filaseleccionada, 2);
                //llenamos los campos del frm con los datos de la fila seleccionada
                String especialidad = (String) vista.jtCitas.getValueAt(filaseleccionada, 3);
                String doctor = (String) vista.jtCitas.getValueAt(filaseleccionada, 4);
                vista.txtCodigo.setText(codigo);
                vista.txtFecha.setText(fecha);
                vista.txtHora.setText(hora);
                vista.txtEspecialidadselect.setText(especialidad);
                vista.txtDoctor.setText(doctor);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        }
    }
        
    //Para utilizar el mouse clicked en la tabla se deben colocar estos metodos obligatorios de mouse event
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}
