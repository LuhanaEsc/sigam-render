package pe.edu.usil.sigam.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = normalizarUrl(
            valor("SIGAM_DB_URL", "jdbc:postgresql://localhost:5432/sigam")
    );
    private static final String USUARIO = valor("SIGAM_DB_USER", "postgres");
    private static final String CLAVE = valor("SIGAM_DB_PASSWORD", "01070820");

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConexionBD() {
    }

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    private static String valor(String nombre, String porDefecto) {
        String v = System.getenv(nombre);
        return (v == null || v.isBlank()) ? porDefecto : v;
    }

    private static String normalizarUrl(String url) {
        if (url == null || url.isBlank()) {
            return "jdbc:postgresql://localhost:5432/sigam";
        }
        if (!url.contains("localhost") && !url.contains("sslmode=")) {
            return url + (url.contains("?") ? "&sslmode=require" : "?sslmode=require");
        }
        return url;
    }
}