/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author emanu
 */
public class Examen {

    private int id;
    private String paciente;
    private String tipoEstudio;
    private String fecha;
    private String ayuno;
    private String indicaciones;
    private String motivo;

    public Examen() {
        this.id = 0;
        this.paciente = "";
        this.tipoEstudio = "";
        this.fecha = "";
        this.ayuno = "";
        this.indicaciones = "";
        this.motivo = "";
    }

    public Examen(int id, String paciente, String tipoEstudio, String fecha, String ayuno, String indicaciones, String motivo) {
        this.id = id;
        this.paciente = paciente;
        this.tipoEstudio = tipoEstudio;
        this.fecha = fecha;
        this.ayuno = ayuno;
        this.indicaciones = indicaciones;
        this.motivo = motivo;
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

    public String getTipoEstudio() {
        return tipoEstudio;
    }

    public void setTipoEstudio(String tipoEstudio) {
        this.tipoEstudio = tipoEstudio;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getAyuno() {
        return ayuno;
    }

    public void setAyuno(String ayuno) {
        this.ayuno = ayuno;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    @Override
    public String toString() {
        return "Examen{" + "id=" + id + ", paciente=" + paciente
                + ", tipoEstudio=" + tipoEstudio + ", fecha=" + fecha
                + ", ayuno=" + ayuno + ", indicaciones=" + indicaciones
                + ", motivo=" + motivo + '}';
    }
}
