package pe.edu.usil.sigam.dao.postgresql;
import java.sql.*; 
import java.util.ArrayList; 
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanCita; 
import pe.edu.usil.sigam.dao.CitaDAO; 
import pe.edu.usil.sigam.util.ConexionBD; 
import pe.edu.usil.sigam.util.DatosException; 

public class PostgreSqlCitaDAO implements CitaDAO { 
    private static final String SELECT = 
        "SELECT c.*, p.fecha, p.turno FROM cita_medica c " 
      + "JOIN programacion_cupos p ON p.id_programacion = c.id_programacion "; 

    @Override 
    public int agregar(BeanCita c) { 
        String sql = "INSERT INTO cita_medica (id_paciente, id_programacion, fecha_registro, estado, costo) " 
                   + "VALUES (?,?,CURRENT_TIMESTAMP,'Programada',?) RETURNING id_cita"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, c.getIdPaciente()); 
            ps.setInt(2, c.getIdProgramacion()); 
            ps.setBigDecimal(3, c.getCosto()); 
            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); } 
        } catch (SQLException e) { 
            throw new DatosException("Error al registrar cita", e); 
        } 
    } 

    @Override 
    public BeanCita buscar(int idCita) { 
        try (Connection cn = ConexionBD.getConexion(); 
             PreparedStatement ps = cn.prepareStatement(SELECT + "WHERE c.id_cita = ?")) { 
            ps.setInt(1, idCita); 
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; } 
        } catch (SQLException e) { 
            throw new DatosException("Error al buscar cita", e); 
        } 
    } 

    @Override 
    public List<BeanCita> buscarVigentesPorPaciente(int idPaciente) { 
        String sql = SELECT + "WHERE c.id_paciente = ? AND c.estado = 'Programada' " 
                   + "AND p.fecha >= CURRENT_DATE ORDER BY p.fecha"; 
        List<BeanCita> lista = new ArrayList<>(); 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, idPaciente); 
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) lista.add(mapear(rs)); } 
            return lista; 
        } catch (SQLException e) { 
            throw new DatosException("Error al listar citas", e); 
        } 
    } 

    @Override 
    public BeanCita buscarCitaDelDia(int idPaciente) { 
        String sql = SELECT + "WHERE c.id_paciente = ? AND c.estado = 'Programada' AND p.fecha = CURRENT_DATE"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, idPaciente); 
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; } 
        } catch (SQLException e) { 
            throw new DatosException("Error al buscar cita del día", e); 
        } 
    } 

    @Override 
    public boolean actualizarProgramacion(int idCita, int idProgramacion) { 
        String sql = "UPDATE cita_medica SET id_programacion = ? WHERE id_cita = ? AND estado = 'Programada'"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, idProgramacion); 
            ps.setInt(2, idCita); 
            return ps.executeUpdate() == 1; 
        } catch (SQLException e) { 
            throw new DatosException("Error al reprogramar cita", e); 
        } 
    }

    @Override 
    public boolean cambiarEstado(int idCita, String estado) { 
        String sql = "UPDATE cita_medica SET estado = ? WHERE id_cita = ?"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setString(1, estado); 
            ps.setInt(2, idCita); 
            return ps.executeUpdate() == 1; 
        } catch (SQLException e) { 
            throw new DatosException("Error al cambiar estado de la cita", e); 
        } 
    } 

    private BeanCita mapear(ResultSet rs) throws SQLException { 
        BeanCita c = new BeanCita(); 
        c.setIdCita(rs.getInt("id_cita")); 
        c.setIdPaciente(rs.getInt("id_paciente")); 
        c.setIdProgramacion(rs.getInt("id_programacion")); 
        c.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime()); 
        c.setEstado(rs.getString("estado")); 
        c.setCosto(rs.getBigDecimal("costo")); 
        c.setFecha(rs.getDate("fecha").toLocalDate()); 
        c.setTurno(rs.getString("turno")); 
        return c; 
    } 
} 