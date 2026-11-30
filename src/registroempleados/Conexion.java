/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package registroempleados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
        "jdbc:mariadb://localhost:3307/registro_empleados?sslMode=disable";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection conectar() {

        try {
            Connection conexion = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("¡Conexión exitosa con MariaDB!");

            return conexion;

        } catch (SQLException e) {

            System.out.println("Error de conexión: " + e.getMessage());

            return null;
        }
    }
}