/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Cita {

    private int codigo;
    private String fecha;
    private String hora;
    private String especialidad;
    private String doctor;
    private String estado;
    private String paciente;

    public Cita() {
        this.codigo = 0;
        this.fecha = "";
        this.hora = "";
        this.especialidad = "";
        this.doctor = "";
        this.estado = "";
        this.paciente = "";
    }

    public Cita(int codigo, String fecha, String hora, String especialidad, String doctor, String estado, String paciente) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.hora = hora;
        this.especialidad = especialidad;
        this.doctor = doctor;
        this.estado = estado;
        this.paciente = paciente;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    @Override
    public String toString() {
        return "Cita{" + "codigo=" + codigo + ", fecha=" + fecha
                + ", hora=" + hora + ", especialidad=" + especialidad
                + ", doctor=" + doctor + ", estado=" + estado
                + ", paciente=" + paciente + '}';
    }
}
