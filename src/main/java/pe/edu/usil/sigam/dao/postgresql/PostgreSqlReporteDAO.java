package pe.edu.usil.sigam.dao.postgresql;

import java.sql.*; 

import java.time.LocalDate; 

import pe.edu.usil.sigam.dao.ReporteDAO; 

import pe.edu.usil.sigam.util.ConexionBD; 

import pe.edu.usil.sigam.util.DatosException; 

  

public class PostgreSqlReporteDAO implements ReporteDAO { 

    private static final String CITAS = "FROM cita_medica c JOIN programacion_cupos p " 

                                      + "ON p.id_programacion = c.id_programacion WHERE p.fecha BETWEEN ? AND ?"; 

  

    @Override public int contarCitas(LocalDate d, LocalDate h) { 

        return contar("SELECT COUNT(*) " + CITAS, d, h); 

    } 

    @Override public int contarInasistencias(LocalDate d, LocalDate h) { 

        return contar("SELECT COUNT(*) " + CITAS + " AND c.estado = 'No asistió'", d, h); 

    } 

    @Override public int sumarCuposProgramados(LocalDate d, LocalDate h) { 

        return contar("SELECT COALESCE(SUM(cupos_programados),0) FROM programacion_cupos " 

                    + "WHERE fecha BETWEEN ? AND ?", d, h); 

    } 

    @Override public int contarCuposUsados(LocalDate d, LocalDate h) { 

        return contar("SELECT COUNT(*) " + CITAS + " AND c.estado IN ('Programada','Atendida')", d, h); 

    } 

    @Override public int contarReferencias(LocalDate d, LocalDate h) { 

        return contar("SELECT COUNT(*) FROM referencia_medica WHERE fecha BETWEEN ? AND ?", d, h); 

    } 

  

    private int contar(String sql, LocalDate desde, LocalDate hasta) { 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setDate(1, Date.valueOf(desde)); 

            ps.setDate(2, Date.valueOf(hasta)); 

            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); } 

        } catch (SQLException e) { 

            throw new DatosException("Error al consolidar el reporte", e); 

        } 

    } 

} 