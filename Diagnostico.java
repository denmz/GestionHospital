/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Diagnostico {

    private int id;
    private String paciente;
    private String fecha;
    private String diagnostico;
    private String estado;
    private String notas;

    public Diagnostico() {
        this.id = 0;
        this.paciente = "";
        this.fecha = "";
        this.diagnostico = "";
        this.estado = "";
        this.notas = "";
    }

    public Diagnostico(String paciente, String diagnostico, String fecha, String estado, String notas) {
        this.id = 0;
        this.paciente = paciente;
        this.diagnostico = diagnostico;
        this.fecha = fecha;
        this.estado = estado;
        this.notas = notas;
    }

    public Diagnostico(int id, String paciente, String fecha, String diagnostico, String estado, String notas) {
        this.id = id;
        this.paciente = paciente;
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.estado = estado;
        this.notas = notas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    @Override
    public String toString() {
        return "Diagnostico{" + "id=" + id + ", paciente=" + paciente
                + ", fecha=" + fecha + ", diagnostico=" + diagnostico
                + ", estado=" + estado + ", notas=" + notas + '}';
    }
}
