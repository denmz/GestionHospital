/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.AdminPaciente;
import Modelo.Paciente;
import Vista.RegistroInterno;
import javax.swing.JOptionPane;

public class CtrlRegistroInterno {

    private final RegistroInterno vista;

    public CtrlRegistroInterno(RegistroInterno vista) {
        this.vista = vista;
    }

    public void agregar() {
        String rol = vista.getRol();
        String id = vista.getId();
        String nombre = vista.getNombreUsuario();
        String correo = vista.getCorreo();
        String pass = vista.getContrasena();

        if (id.isEmpty() || nombre.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID, Nombre y Contrasena son obligatorios.");
            return;
        }

        Paciente p = new Paciente(id, nombre, pass, rol, correo);
        AdminPaciente dao = new AdminPaciente();
        if (dao.registrarPaciente(p)) {
            JOptionPane.showMessageDialog(null, "Paciente registrado exitosamente.");
            vista.limpiarCampos();
        }
    }
}
