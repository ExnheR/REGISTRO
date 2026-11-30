/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package registroempleados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    public boolean guardar(Empleados empleado) {

        String sql = "INSERT INTO empleados "
                + "(nombre, documento, cargo, area, salario, fecha_ingreso) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        Connection con = Conexion.conectar();

        if (con == null) {
            return false;
        }

        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, empleado.getNombre());
            ps.setInt(2, empleado.getDocumento());
            ps.setString(3, empleado.getCargo());
            ps.setString(4, empleado.getArea());
            ps.setDouble(5, empleado.getSalario());
            ps.setString(6, empleado.getFechaI());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }
    
    // Método para consultar todos los empleados
    public List<Empleados> listar() {

        List<Empleados> empleados = new ArrayList<>();

        String sql = "SELECT * FROM empleados";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Empleados empleado = new Empleados();

                empleado.setNombre(rs.getString("nombre"));
                empleado.setDocumento(rs.getInt("documento"));
                empleado.setCargo(rs.getString("cargo"));
                empleado.setArea(rs.getString("area"));
                empleado.setSalario(rs.getDouble("salario"));
                empleado.setFechaI(rs.getString("fecha_ingreso"));

                empleados.add(empleado);
            }

        } catch (SQLException e) {

            System.out.println("Error al cargar empleados: " + e.getMessage());
        }

        return empleados;
    }

}

