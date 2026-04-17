/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public abstract class Usuario {

    private String id;
    private String nombre;
    private String pass;
    private String rol;

    public Usuario() {
        this.id = "";
        this.nombre = "";
        this.pass = "";
        this.rol = "";
    }

    public Usuario(String id, String nombre, String pass, String rol) {
        this.id = id;
        this.nombre = nombre;
        this.pass = pass;
        this.rol = rol;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nombre=" + nombre + ", rol=" + rol + "}";
    }
}
