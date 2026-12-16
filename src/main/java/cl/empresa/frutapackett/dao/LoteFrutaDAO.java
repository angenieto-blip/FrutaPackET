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
        String sql = "SELECT l.*, t.nombre_tipo, a.rut, a.nombre AS nombre_agricultor, a.comuna, a.telefono " +
                "FROM lote_fruta l " +
                "INNER JOIN tipo_fruta t ON l.id_tipo = t.id_tipo " +
                "INNER JOIN agricultor a ON l.id_agricultor = a.id_agricultor " +
                "ORDER BY l.codigo_lote ASC";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LoteFruta lote = mapearLote(rs);
                if (lote != null) {
                    lista.add(lote);
                }
            }
        }
        return lista;
    }

    public List<LoteFruta> listarPorEstado(String estado) throws SQLException {
        List<LoteFruta> lista = new ArrayList<>();
        String sql = "SELECT l.*, t.nombre_tipo, a.rut, a.nombre AS nombre_agricultor, a.comuna, a.telefono " +
                "FROM lote_fruta l " +
                "INNER JOIN tipo_fruta t ON l.id_tipo = t.id_tipo " +
                "INNER JOIN agricultor a ON l.id_agricultor = a.id_agricultor " +
                "WHERE l.estado = ? " +
                "ORDER BY l.codigo_lote ASC";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    LoteFruta lote = mapearLote(rs);
                    if (lote != null) {
                        lista.add(lote);
                    }
                }
            }
        }
        return lista;
    }

    private LoteFruta mapearLote(ResultSet rs) throws SQLException {
        Agricultor agr = new Agricultor(
                rs.getInt("id_agricultor"),
                rs.getString("rut"),
                rs.getString("nombre_agricultor"),
                rs.getString("comuna"),
                rs.getString("telefono")
        );

        String codigo = rs.getString("codigo_lote");
        LocalDate fecha = rs.getDate("fecha_ingreso").toLocalDate();
        int idTipo = rs.getInt("id_tipo");
        double peso = rs.getDouble("peso_kg");
        String calibre = rs.getString("calibre");
        String estado = rs.getString("estado");
        boolean sag = rs.getBoolean("certificado_sag");

        if (idTipo == 1) {
            return new Manzana(codigo, fecha, agr, peso, calibre, estado, sag,
                    rs.getString("variedad_manzana"), rs.getBoolean("encerado_manzana"));
        } else if (idTipo == 2) {
            return new Pera(codigo, fecha, agr, peso, calibre, estado, sag,
                    rs.getDouble("firmeza_pera"), rs.getBoolean("atmosfera_pera"));
        } else if (idTipo == 3) {
            return new Cereza(codigo, fecha, agr, peso, calibre, estado, sag,
                    rs.getDouble("brix_cereza"), rs.getString("embalaje_cereza"));
        }
        return null;
    }

    public boolean insertar(LoteFruta lote) throws SQLException {
        String sql = "INSERT INTO lote_fruta (codigo_lote, fecha_ingreso, id_tipo, id_agricultor, " +
                "peso_kg, calibre, estado, certificado_sag, variedad_manzana, encerado_manzana, " +
                "firmeza_pera, atmosfera_pera, brix_cereza, embalaje_cereza) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, lote.getCodigoLote());
            ps.setDate(2, Date.valueOf(lote.getFechaIngreso()));
            ps.setInt(3, lote.getIdTipo());
            ps.setInt(4, lote.getAgricultor().getIdAgricultor());
            ps.setDouble(5, lote.getPesoKg());
            ps.setString(6, lote.getCalibre());
            ps.setString(7, lote.getEstado());
            ps.setBoolean(8, lote.isCertificadoSag());

            if (lote instanceof Manzana) {
                Manzana m = (Manzana) lote;
                ps.setString(9, m.getVariedadManzana());
                ps.setBoolean(10, m.isEnceradoManzana());
                ps.setNull(11, Types.DECIMAL);
                ps.setNull(12, Types.BOOLEAN);
                ps.setNull(13, Types.DECIMAL);
                ps.setNull(14, Types.VARCHAR);
            } else if (lote instanceof Pera) {
                Pera p = (Pera) lote;
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
                ps.setDouble(11, p.getFirmezaPera());
                ps.setBoolean(12, p.isAtmosferaPera());
                ps.setNull(13, Types.DECIMAL);
                ps.setNull(14, Types.VARCHAR);
            } else if (lote instanceof Cereza) {
                Cereza c = (Cereza) lote;
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
                ps.setNull(11, Types.DECIMAL);
                ps.setNull(12, Types.BOOLEAN);
                ps.setDouble(13, c.getBrixCereza());
                ps.setString(14, c.getEmbalajeCereza());
            }

            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizarEstado(String codigoLote, String nuevoEstado) throws SQLException {
        String sql = "UPDATE lote_fruta SET estado = ? WHERE codigo_lote = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setString(2, codigoLote);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(String codigoLote) throws SQLException {
        String sql = "DELETE FROM lote_fruta WHERE codigo_lote = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigoLote);
            return ps.executeUpdate() > 0;
        }
    }
}