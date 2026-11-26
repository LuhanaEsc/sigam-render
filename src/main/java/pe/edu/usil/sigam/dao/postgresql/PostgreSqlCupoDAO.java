package pe.edu.usil.sigam.dao.postgresql;
import java.sql.*; 
import java.time.LocalDate; 
import java.util.ArrayList; 
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanCupo; 
import pe.edu.usil.sigam.dao.CupoDAO; 
import pe.edu.usil.sigam.util.ConexionBD; 
import pe.edu.usil.sigam.util.DatosException; 

public class PostgreSqlCupoDAO implements CupoDAO { 
    private static final String CITAS_ACTIVAS = 
        "(SELECT COUNT(*) FROM cita_medica c WHERE c.id_programacion = p.id_programacion " 
      + "AND c.estado IN ('Programada','Atendida'))"; 

    @Override 
    public boolean buscarDuplicado(BeanCupo c) { 
        String sql = "SELECT 1 FROM programacion_cupos WHERE id_consultorio = ? AND fecha = ? AND turno = ?"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, c.getIdConsultorio()); 
            ps.setDate(2, Date.valueOf(c.getFecha())); 
            ps.setString(3, c.getTurno()); 
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); } 
        } catch (SQLException e) { 
            throw new DatosException("Error al verificar duplicado", e); 
        } 
    } 

    @Override 
    public int agregar(BeanCupo c) { 
        String sql = "INSERT INTO programacion_cupos (id_consultorio, id_medico, fecha, turno, cupos_programados) " 
                   + "VALUES (?,?,?,?,?) RETURNING id_programacion"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, c.getIdConsultorio()); 
            ps.setInt(2, c.getIdMedico()); 
            ps.setDate(3, Date.valueOf(c.getFecha())); 
            ps.setString(4, c.getTurno()); 
            ps.setInt(5, c.getCuposProgramados()); 
            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); } 
        } catch (SQLException e) { 
            throw new DatosException("Error al programar cupos", e); 
        } 
    } 

    @Override 
    public BeanCupo buscar(int idProgramacion) { 
        String sql = "SELECT p.*, " + CITAS_ACTIVAS + " AS citas FROM programacion_cupos p WHERE id_programacion = ?"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, idProgramacion); 
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; } 
        } catch (SQLException e) { 
            throw new DatosException("Error al buscar programación", e); 
        } 
    } 

    @Override 
    public int contarCitasAsignadas(int idProgramacion) { 
        BeanCupo c = buscar(idProgramacion); 
        return c == null ? 0 : c.getCitasAsignadas(); 
    } 

    @Override 
    public boolean actualizar(BeanCupo c) { 
        String sql = "UPDATE programacion_cupos SET cupos_programados = ? WHERE id_programacion = ?"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, c.getCuposProgramados()); 
            ps.setInt(2, c.getIdProgramacion()); 
            return ps.executeUpdate() == 1; 
        } catch (SQLException e) { 
            throw new DatosException("Error al actualizar cupos", e); 
        } 
    } 

    @Override 
    public List<BeanCupo> listarCupos(LocalDate desde, LocalDate hasta) { 
        String sql = "SELECT p.*, " + CITAS_ACTIVAS + " AS citas FROM programacion_cupos p " 
                   + "WHERE fecha BETWEEN ? AND ? ORDER BY fecha, turno"; 
        List<BeanCupo> lista = new ArrayList<>(); 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setDate(1, Date.valueOf(desde)); 
            ps.setDate(2, Date.valueOf(hasta)); 
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) lista.add(mapear(rs)); } 
            return lista; 
        } catch (SQLException e) { 
            throw new DatosException("Error al listar cupos", e); 
        } 
    } 

    @Override 
    public boolean verificarCupo(int idProgramacion) { 
        BeanCupo c = buscar(idProgramacion); 
        return c != null && c.getCitasAsignadas() < c.getCuposProgramados(); 
    } 

    private BeanCupo mapear(ResultSet rs) throws SQLException { 
        BeanCupo c = new BeanCupo(); 
        c.setIdProgramacion(rs.getInt("id_programacion")); 
        c.setIdConsultorio(rs.getInt("id_consultorio")); 
        c.setIdMedico(rs.getInt("id_medico")); 
        c.setFecha(rs.getDate("fecha").toLocalDate()); 
        c.setTurno(rs.getString("turno")); 
        c.setCuposProgramados(rs.getInt("cupos_programados")); 
        c.setCitasAsignadas(rs.getInt("citas")); 
        return c; 
    } 
} 