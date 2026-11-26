package pe.edu.usil.sigam.dao.postgresql;
import java.sql.*; 
import java.util.ArrayList; 
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanOrdenAtencion; 
import pe.edu.usil.sigam.bean.BeanTriaje; 
import pe.edu.usil.sigam.dao.TriajeDAO; 
import pe.edu.usil.sigam.util.ConexionBD; 
import pe.edu.usil.sigam.util.DatosException; 

public class PostgreSqlTriajeDAO implements TriajeDAO { 
    /** Cola de pacientes con asistencia confirmada y sin triaje, por orden de ticket. */ 
    @Override 

    public List<BeanOrdenAtencion> listarCola() { 
        String sql = "SELECT * FROM orden_atencion WHERE estado = 'En espera' " 
                   + "AND fecha_hora::date = CURRENT_DATE ORDER BY numero_ticket"; 
        List<BeanOrdenAtencion> cola = new ArrayList<>(); 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql); 
             ResultSet rs = ps.executeQuery()) { 
            while (rs.next()) { 
                BeanOrdenAtencion o = new BeanOrdenAtencion(); 
                o.setIdOrdenAtencion(rs.getInt("id_orden_atencion")); 
                o.setIdPaciente(rs.getInt("id_paciente")); 
                o.setNumeroTicket(rs.getInt("numero_ticket")); 
                o.setEstado(rs.getString("estado")); 
                o.setOrigen(rs.getString("origen")); 
                cola.add(o); 
            } 
            return cola; 
        } catch (SQLException e) { 
            throw new DatosException("Error al listar la cola de triaje", e); 
        } 
    } 

    /** Guarda el triaje y pasa la orden al estado "Triado" en una sola transacción. */ 
    @Override 
    public int agregar(BeanTriaje t) { 
        String sql = "INSERT INTO triaje (id_orden_atencion, id_enfermero, fecha_hora, temperatura, " 
                   + "presion_arterial, frecuencia_cardiaca, peso, talla, sintomas, prioridad) " 
                   + "VALUES (?,?,CURRENT_TIMESTAMP,?,?,?,?,?,?,?) RETURNING id_triaje"; 
        String sqlOrden = "UPDATE orden_atencion SET estado = 'Triado' WHERE id_orden_atencion = ?"; 
        try (Connection cn = ConexionBD.getConexion()) { 
            cn.setAutoCommit(false); 
            try (PreparedStatement ps = cn.prepareStatement(sql); 
                 PreparedStatement psO = cn.prepareStatement(sqlOrden)) { 
                ps.setInt(1, t.getIdOrdenAtencion()); 
                ps.setInt(2, t.getIdEnfermero()); 
                ps.setBigDecimal(3, t.getTemperatura()); 
                ps.setString(4, t.getPresionArterial()); 
                ps.setInt(5, t.getFrecuenciaCardiaca()); 
                ps.setBigDecimal(6, t.getPeso()); 
                ps.setBigDecimal(7, t.getTalla()); 
                ps.setString(8, t.getSintomas()); 
                ps.setString(9, t.getPrioridad()); 

                int id; 
                try (ResultSet rs = ps.executeQuery()) { rs.next(); id = rs.getInt(1); } 
                psO.setInt(1, t.getIdOrdenAtencion()); 
                psO.executeUpdate(); 
                cn.commit(); 
                return id; 
            } catch (SQLException e) { 
                cn.rollback(); 
                throw e; 
            } 
        } catch (SQLException e) { 
            throw new DatosException("Error al registrar triaje", e); 
        } 
    } 

    @Override 
    public BeanTriaje buscarPorOrden(int idOrdenAtencion) { 
        String sql = "SELECT * FROM triaje WHERE id_orden_atencion = ?"; 
        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 
            ps.setInt(1, idOrdenAtencion); 
            try (ResultSet rs = ps.executeQuery()) { 
                if (!rs.next()) return null; 
                BeanTriaje t = new BeanTriaje(); 
                t.setIdTriaje(rs.getInt("id_triaje")); 
                t.setIdOrdenAtencion(idOrdenAtencion); 
                t.setIdEnfermero(rs.getInt("id_enfermero")); 
                t.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime()); 
                t.setTemperatura(rs.getBigDecimal("temperatura")); 
                t.setPresionArterial(rs.getString("presion_arterial")); 
                t.setFrecuenciaCardiaca(rs.getInt("frecuencia_cardiaca")); 
                t.setPeso(rs.getBigDecimal("peso")); 
                t.setTalla(rs.getBigDecimal("talla")); 
                t.setSintomas(rs.getString("sintomas")); 
                t.setPrioridad(rs.getString("prioridad")); 
                return t; 
            } 
        } catch (SQLException e) { 
            throw new DatosException("Error al buscar triaje", e); 
        } 
    } 
} 