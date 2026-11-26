package pe.edu.usil.sigam.dao.postgresql;
import java.sql.*; 
import pe.edu.usil.sigam.bean.BeanPaciente; 
import pe.edu.usil.sigam.dao.PacienteDAO; 
import pe.edu.usil.sigam.util.ConexionBD; 
import pe.edu.usil.sigam.util.DatosException; 

public class PostgreSqlPacienteDAO implements PacienteDAO {
    @Override 
    public BeanPaciente buscarPorDNI(String dni) { 
        String sql = "SELECT * FROM paciente WHERE dni = ?"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setString(1, dni); 
            try (ResultSet rs = ps.executeQuery()) { 
                if (!rs.next()) return null; 
                BeanPaciente p = new BeanPaciente(); 
                p.setIdPaciente(rs.getInt("id_paciente")); 
                p.setDni(rs.getString("dni")); 
                p.setNombres(rs.getString("nombres")); 
                p.setApellidos(rs.getString("apellidos")); 
                Date fn = rs.getDate("fecha_nacimiento"); 
                p.setFechaNacimiento(fn == null ? null : fn.toLocalDate()); 
                p.setSexo(rs.getString("sexo")); 
                p.setTelefono(rs.getString("telefono")); 
                p.setCorreo(rs.getString("correo")); 
                p.setDireccion(rs.getString("direccion")); 
                p.setCondicionSis(rs.getString("condicion_sis")); 
                p.setEstadoValidacion(rs.getString("estado_validacion")); 
                return p; 
            } 
        } catch (SQLException e) { 
            throw new DatosException("Error al buscar paciente", e); 
        } 
    } 
    /** Inserta el paciente y apertura su historia clínica en la misma transacción (RN04). */ 
    @Override 
    public int agregar(BeanPaciente p) { 
        String sqlPac = "INSERT INTO paciente (dni, nombres, apellidos, fecha_nacimiento, sexo, telefono, " 
                      + "correo, direccion, condicion_sis, estado_validacion) " 
                      + "VALUES (?,?,?,?,?,?,?,?,?,?) RETURNING id_paciente"; 
        String sqlHc = "INSERT INTO historia_clinica (id_paciente, fecha_apertura) VALUES (?, CURRENT_DATE)"; 
        try (Connection cn = ConexionBD.getConexion()) { 
            cn.setAutoCommit(false); 
            try (PreparedStatement ps = cn.prepareStatement(sqlPac); 
                 PreparedStatement psHc = cn.prepareStatement(sqlHc)) { 
                ps.setString(1, p.getDni()); 
                ps.setString(2, p.getNombres()); 
                ps.setString(3, p.getApellidos()); 
                ps.setDate(4, p.getFechaNacimiento() == null ? null : Date.valueOf(p.getFechaNacimiento())); 
                ps.setString(5, p.getSexo()); 
                ps.setString(6, p.getTelefono()); 
                ps.setString(7, p.getCorreo()); 
                ps.setString(8, p.getDireccion()); 
                ps.setString(9, p.getCondicionSis()); 
                ps.setString(10, p.getEstadoValidacion()); 
                
                int id; 
                try (ResultSet rs = ps.executeQuery()) { rs.next(); id = rs.getInt(1); } 
                psHc.setInt(1, id); 
                psHc.executeUpdate(); 
                cn.commit(); 
                return id; 
            } catch (SQLException e) { 
                cn.rollback(); 
                throw e; 
            } 
        } catch (SQLException e) { 
            throw new DatosException("Error al registrar paciente", e); 
        } 
    } 

    @Override 
    public boolean actualizar(BeanPaciente p) { 
        String sql = "UPDATE paciente SET telefono = ?, correo = ?, direccion = ?, condicion_sis = ? WHERE dni = ?"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setString(1, p.getTelefono()); 
            ps.setString(2, p.getCorreo()); 
            ps.setString(3, p.getDireccion()); 
            ps.setString(4, p.getCondicionSis()); 
            ps.setString(5, p.getDni()); 
            return ps.executeUpdate() == 1; 
        } catch (SQLException e) { 
            throw new DatosException("Error al actualizar paciente", e); 
        } 
    } 
} 