/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Paciente extends Usuario {

    private String correo;

    public Paciente() {
        super();
        this.correo = "";
    }

    public Paciente(String id, String nombre, String pass, String rol, String correo) {
        super(id, nombre, pass, rol);
        this.correo = correo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "Paciente{id=" + getId() + ", nombre=" + getNombre() + ", correo=" + correo + "}";
    }
}
