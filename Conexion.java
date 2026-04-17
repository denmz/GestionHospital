/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.*;

public class Conexion {

    private Connection conexion = null;
    private String servidor = "localhost:3306";
    private String database = "csproyectohospital";
    private String usuario = "root";
    private String password = "";
    private String url = "";

    public Conexion(String servidor, String database, String usuario, String password) {
        try {
            this.servidor = servidor;
            this.database = database;
            Class.forName("com.mysql.jdbc.Driver");
            url = "jdbc:mysql://" + servidor + "/" + database + "?autoReconnect=true&useSSL=false";
            conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexion con BD " + url + "...OK");
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public Conexion() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            url = "jdbc:mysql://" + servidor + "/" + database + "?autoReconnect=true&useSSL=false";
            conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexion " + url + "ok");
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public PreparedStatement crearPreparedStatement(String sql) throws SQLException {
        return conexion.prepareStatement(sql);
    }

    public Statement crearStatement() throws SQLException {
        return conexion.createStatement();
    }

    public Connection getConexion() {
        return conexion;
    }

    public Connection cerrarConexion() {
        try {
            conexion.close();
            System.out.println("Conexion Cerrada  " + url + "ok");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        conexion = null;
        return conexion;
    }

}
