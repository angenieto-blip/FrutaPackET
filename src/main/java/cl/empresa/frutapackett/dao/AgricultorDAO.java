package cl.empresa.frutapackett.dao;

import cl.empresa.frutapackett.conexiones.ConexionBD;
import cl.empresa.frutapackett.model.Agricultor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AgricultorDAO {

    public List<Agricultor> listarTodos() throws SQLException {
        List<Agricultor> lista = new ArrayList<>();
        String sql = "SELECT id_agricultor, rut, nombre, comuna, telefono FROM agricultor ORDER BY nombre";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Agricultor a = new Agricultor(
                        rs.getInt("id_agricultor"),
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("comuna"),
                        rs.getString("telefono")
                );
                lista.add(a);
            }
        }
        return lista;
    }

    public boolean insertar(Agricultor agricultor) throws SQLException {
        String sql = "INSERT INTO agricultor (rut, nombre, comuna, telefono) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, agricultor.getRut());
            ps.setString(2, agricultor.getNombre());
            ps.setString(3, agricultor.getComuna());
            ps.setString(4, agricultor.getTelefono());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Agricultor agricultor) throws SQLException {
        String sql = "UPDATE agricultor SET rut = ?, nombre = ?, comuna = ?, telefono = ? WHERE id_agricultor = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, agricultor.getRut());
            ps.setString(2, agricultor.getNombre());
            ps.setString(3, agricultor.getComuna());
            ps.setString(4, agricultor.getTelefono());
            ps.setInt(5, agricultor.getIdAgricultor());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idAgricultor) throws SQLException {
        String sql = "DELETE FROM agricultor WHERE id_agricultor = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAgricultor);
            return ps.executeUpdate() > 0;
        }
    }
}