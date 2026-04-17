/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Receta {

    private int id;
    private String paciente;
    private String fecha;
    private String medicamento;
    private String dosis;
    private String frecuencia;
    private String presentacion;
    private String duracion;
    private String indicaciones;

    public Receta() {
        this.id = 0;
        this.paciente = "";
        this.fecha = "";
        this.medicamento = "";
        this.dosis = "";
        this.frecuencia = "";
        this.presentacion = "";
        this.duracion = "";
        this.indicaciones = "";
    }

    public Receta(int id, String paciente, String fecha, String medicamento, String dosis,
            String frecuencia, String presentacion, String duracion, String indicaciones) {
        this.id = id;
        this.paciente = paciente;
        this.fecha = fecha;
        this.medicamento = medicamento;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.presentacion = presentacion;
        this.duracion = duracion;
        this.indicaciones = indicaciones;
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

    public String getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(String medicamento) {
        this.medicamento = medicamento;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }

    @Override
    public String toString() {
        return "Receta{" + "id=" + id + ", paciente=" + paciente
                + ", fecha=" + fecha + ", medicamento=" + medicamento
                + ", dosis=" + dosis + ", frecuencia=" + frecuencia
                + ", presentacion=" + presentacion + ", duracion=" + duracion
                + ", indicaciones=" + indicaciones + '}';
    }
}
