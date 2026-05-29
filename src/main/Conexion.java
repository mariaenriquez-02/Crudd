package main;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    Connection conectar = null;

    String usuario = "root";
    String contraseña = "123456789";
    String bd = "CRUD_MRES";
    String ip = "localhost";
    String puerto = "3306";

    String cadena = "jdbc:mysql://" + ip + ":" + puerto + "/" + bd;

    public Connection establecerConexion() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conectar = DriverManager.getConnection(cadena, usuario, contraseña);

            System.out.println("Se conectó correctamente");

        } catch (Exception e) {

            System.out.println("Error de conexión: " + e.toString());
        }

        return conectar;
    }
}