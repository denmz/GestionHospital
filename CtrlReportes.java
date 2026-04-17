/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.AdminMedico;
import Vista.pnlReportes;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CtrlReportes {

    private final pnlReportes vista;

    public CtrlReportes(pnlReportes vista) {
        this.vista = vista;
    }

    private String convertirFecha(String fechaDdMmAnio) {
        SimpleDateFormat entrada = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat salida = new SimpleDateFormat("yyyy-MM-dd");
        entrada.setLenient(false);
        try {
            Date fecha = entrada.parse(fechaDdMmAnio);
            return salida.format(fecha);
        } catch (ParseException ex) {
            return null;
        }
    }

    public void buscarReporte() {
        String fechaInicio = vista.getFechaInicio();
        String fechaFin = vista.getFechaFin();

        if (fechaInicio.isEmpty() || fechaInicio.equals("dd/mm/aaaa")
                || fechaFin.isEmpty() || fechaFin.equals("dd/mm/aaaa")) {
            JOptionPane.showMessageDialog(null, "Ingrese ambas fechas para buscar el reporte.");
            return;
        }

        String inicioConvertido = convertirFecha(fechaInicio);
        String finConvertido = convertirFecha(fechaFin);

        if (inicioConvertido == null || finConvertido == null) {
            JOptionPane.showMessageDialog(null, "Formato de fecha invalido. Ejemplo: 12/05/2025");
            return;
        }

        DefaultTableModel modelo = (DefaultTableModel) vista.getTabla().getModel();
        modelo.setRowCount(0);

        AdminMedico dao = new AdminMedico();
        ArrayList<Object[]> lista = dao.listarReporte(inicioConvertido, finConvertido);

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se encontraron los registros en ese rango de fechas.");
            return;
        }

        for (Object[] fila : lista) {
            modelo.addRow(fila);
        }
    }

    public void mostrarTodos() {
        DefaultTableModel modelo = (DefaultTableModel) vista.getTabla().getModel();
        modelo.setRowCount(0);
        AdminMedico dao = new AdminMedico();
        ArrayList<Object[]> lista = dao.listarReporteTodos();
        int i = 0;
        for (Object[] fila : lista) {
            modelo.addRow(lista.get(i));
            i++;
        }
    }

    public void exportarTXT() {
        DefaultTableModel modelo = (DefaultTableModel) vista.getTabla().getModel();
        if (modelo.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "No hay datos en la tabla para exportar. realice una busqueda primero.");
            return;
        }

        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        chooser.setDialogTitle("Guardar reporte como TXT");
        chooser.setSelectedFile(new File("reporte_medicos.txt"));
        int resultado = chooser.showSaveDialog(null);

        if (resultado == javax.swing.JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();
            BufferedWriter bw = null;
            try {
                bw = new BufferedWriter(new FileWriter(archivo));
                bw.write("=== Reporte de Citas por medico ===");
                bw.newLine();
                bw.write("Medico |Especialidad | Atendidas | Canceladas | No Asistidas | Tasa Asistencia");
                bw.newLine();
                bw.write("----------------------------------------------------------------------------------------------------");
                bw.newLine();
                for (int i = 0; i < modelo.getRowCount(); i++) {
                    bw.write(modelo.getValueAt(i, 0) + " | "
                            + modelo.getValueAt(i, 1) + " | "
                            + modelo.getValueAt(i, 2) + " | "
                            + modelo.getValueAt(i, 3) + " | "
                            + modelo.getValueAt(i, 4) + " | "
                            + modelo.getValueAt(i, 5));
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(null, "Reporte guardado en:\n" + archivo.getAbsolutePath());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error al guardar el archivo: " + ex.getMessage());
            } finally {
                if (bw != null) {
                    try {
                        bw.close();
                    } catch (IOException ex) {
                    }
                }
            }
        }
    }
}
