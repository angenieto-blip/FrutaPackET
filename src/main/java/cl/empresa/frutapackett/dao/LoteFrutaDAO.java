package cl.empresa.frutapackett.dao;

import cl.empresa.frutapackett.conexiones.ConexionBD;
import cl.empresa.frutapackett.model.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LoteFrutaDAO {

    public List<LoteFruta> listarTodos() throws SQLException {
        List<LoteFruta> lista = new ArrayList<>();
        String sql = "SELECT l.*, a.rut, a.nombre AS nombre_agricultor, a.comuna, a.telefono " +
                "FROM lote_fruta l " +
                "INNER JOIN agricultor a ON l.id_agricultor = a.id_agricultor " +
                "ORDER BY l.id_lote DESC";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Agricultor agr = new Agricultor(
                        rs.getInt("id_agricultor"),
                        rs.getString("rut"),
                        rs.getString("nombre_agricultor"),
                        rs.getString("comuna"),
                        rs.getString("telefono")
                );

                int idLote = rs.getInt("id_lote");
                String codigo = rs.getString("codigo_lote");
                String tipo = rs.getString("tipo_fruta");
                String variedad = rs.getString("variedad");
                double kilos = rs.getDouble("kilos_netos");
                String calibre = rs.getString("calibre");
                LocalDate fecha = rs.getDate("fecha_cosecha").toLocalDate();
                String estado = rs.getString("estado");

                LoteFruta lote = null;
                if ("Manzana".equalsIgnoreCase(tipo)) {
                    lote = new Manzana(idLote, codigo, variedad, kilos, calibre, fecha, estado, agr, rs.getBoolean("encerada"));
                } else if ("Pera".equalsIgnoreCase(tipo)) {
                    lote = new Pera(idLote, codigo, variedad, kilos, calibre, fecha, estado, agr, rs.getDouble("firmeza_libras"));
                } else if ("Cereza".equalsIgnoreCase(tipo)) {
                    lote = new Cereza(idLote, codigo, variedad, kilos, calibre, fecha, estado, agr, rs.getDouble("grados_brix"));
                }

                if (lote != null) {
                    lista.add(lote);
                }
            }
        }
        return lista;
    }

    public boolean insertar(LoteFruta lote) throws SQLException {
        String sql = "INSERT INTO lote_fruta (codigo_lote, tipo_fruta, variedad, kilos_netos, calibre, " +
                "fecha_cosecha, estado, id_agricultor, encerada, firmeza_libras, grados_brix) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, lote.getCodigoLote());
            ps.setString(2, lote.getTipoFruta());
            ps.setString(3, lote.getVariedad());
            ps.setDouble(4, lote.getKilosNetos());
            ps.setString(5, lote.getCalibre());
            ps.setDate(6, Date.valueOf(lote.getFechaCosecha()));
            ps.setString(7, lote.getEstado());
            ps.setInt(8, lote.getAgricultor().getIdAgricultor());

            if (lote instanceof Manzana) {
                ps.setBoolean(9, ((Manzana) lote).isEncerada());
                ps.setNull(10, Types.DECIMAL);
                ps.setNull(11, Types.DECIMAL);
            } else if (lote instanceof Pera) {
                ps.setNull(9, Types.BOOLEAN);
                ps.setDouble(10, ((Pera) lote).getFirmezaLibras());
                ps.setNull(11, Types.DECIMAL);
            } else if (lote instanceof Cereza) {
                ps.setNull(9, Types.BOOLEAN);
                ps.setNull(10, Types.DECIMAL);
                ps.setDouble(11, ((Cereza) lote).getGradosBrix());
            }

            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizarEstado(int idLote, String nuevoEstado) throws SQLException {
        String sql = "UPDATE lote_fruta SET estado = ? WHERE id_lote = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, idLote);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idLote) throws SQLException {
        String sql = "DELETE FROM lote_fruta WHERE id_lote = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLote);
            return ps.executeUpdate() > 0;
        }
    }
}
