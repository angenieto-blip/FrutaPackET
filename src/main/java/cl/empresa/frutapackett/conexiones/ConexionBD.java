package cl.empresa.frutapackett.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/frutapack?useSSL=false&serverTimezone=America/Santiago";
    private static final String USER = "root";
    private static final String PASS = "angelputo"; // Cambia aquí si tu MySQL tiene contraseña

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
