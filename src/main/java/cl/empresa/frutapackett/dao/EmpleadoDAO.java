package cl.empresa.frutapackett.dao;

import cl.empresa.frutapackett.conexiones.ConexionBD;
import cl.empresa.frutapackett.model.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    public List<Empleado> listarTodos() throws SQLException {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT id_empleado, rut, nombre, cargo FROM empleado ORDER BY cargo ASC, nombre ASC";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Empleado(
                        rs.getInt("id_empleado"),
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("cargo")
                ));
            }
        }
        return lista;
    }

    public boolean insertar(Empleado empleado) throws SQLException {
        try (Connection con = ConexionBD.obtenerConexion()) {
            // Si el nuevo empleado entra como Jefe de Packing, degradamos al jefe actual a Operario
            if ("Jefe de Packing".equals(empleado.getCargo())) {
                degradarJefeActual(con);
            }

            String sql = "INSERT INTO empleado (rut, nombre, cargo) VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, empleado.getRut());
                ps.setString(2, empleado.getNombre());
                ps.setString(3, empleado.getCargo());
                return ps.executeUpdate() > 0;
            }
        }
    }

    // Solo permite editar el cargo; si pasa a Jefe de Packing, degrada automáticamente al jefe anterior
    public boolean cambiarCargo(int idEmpleado, String nuevoCargo) throws SQLException {
        try (Connection con = ConexionBD.obtenerConexion()) {
            if ("Jefe de Packing".equals(nuevoCargo)) {
                degradarJefeActual(con);
            }

            String sql = "UPDATE empleado SET cargo = ? WHERE id_empleado = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, nuevoCargo);
                ps.setInt(2, idEmpleado);
                return ps.executeUpdate() > 0;
            }
        }
    }

    private void degradarJefeActual(Connection con) throws SQLException {
        String sql = "UPDATE empleado SET cargo = 'Operario' WHERE cargo = 'Jefe de Packing'";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }
}
