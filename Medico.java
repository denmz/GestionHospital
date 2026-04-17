/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Medico {

    private int id;
    private String nombre;
    private String especialidad;
    private String cedula;
    private String horario;
    private String estado;
    private String contraseña;

    public Medico() {
        this.id = 0;
        this.nombre = "";
        this.especialidad = "";
        this.cedula = "";
        this.horario = "";
        this.estado = "activo";
        this.contraseña = "";
    }

    public Medico(int id, String nombre, String especialidad, String cedula, String horario, String estado, String contraseña) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cedula = cedula;
        this.horario = horario;
        this.estado = estado;
        this.contraseña = contraseña;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    @Override
    public String toString() {
        return "Medico{" + "id=" + id + ", nombre=" + nombre
                + ", especialidad=" + especialidad + ", cedula=" + cedula
                + ", horario=" + horario + ", estado=" + estado + '}';
    }
}
