package pe.edu.usil.sigam.dao.postgresql;

import java.sql.*; 

import pe.edu.usil.sigam.bean.BeanOrdenAtencion; 

import pe.edu.usil.sigam.dao.OrdenAtencionDAO; 

import pe.edu.usil.sigam.util.ConexionBD; 

import pe.edu.usil.sigam.util.DatosException; 

  

public class PostgreSqlOrdenAtencionDAO implements OrdenAtencionDAO { 

  

    /** El correlativo de tickets se reinicia cada día. */ 

    @Override 

    public int siguienteTicket() { 

        String sql = "SELECT COALESCE(MAX(numero_ticket), 0) + 1 FROM orden_atencion " 

                   + "WHERE fecha_hora::date = CURRENT_DATE"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql); 

             ResultSet rs = ps.executeQuery()) { 

            rs.next(); 

            return rs.getInt(1); 

        } catch (SQLException e) { 

            throw new DatosException("Error al generar ticket", e); 

        } 

    } 

  

    @Override 

    public int agregar(BeanOrdenAtencion o) { 

        String sql = "INSERT INTO orden_atencion (id_paciente, id_cita, fecha_hora, estado, numero_ticket, origen) " 

                   + "VALUES (?,?,CURRENT_TIMESTAMP,'En espera',?,?) RETURNING id_orden_atencion"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setInt(1, o.getIdPaciente()); 

            if (o.getIdCita() == null) ps.setNull(2, Types.INTEGER); else ps.setInt(2, o.getIdCita()); 

            ps.setInt(3, o.getNumeroTicket()); 

            ps.setString(4, o.getOrigen()); 

            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); } 

        } catch (SQLException e) { 

            throw new DatosException("Error al generar orden de atención", e); 

        } 

    } 

  

    @Override 

    public boolean actualizarEstado(int idOrdenAtencion, String estado) { 

        String sql = "UPDATE orden_atencion SET estado = ? WHERE id_orden_atencion = ?"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setString(1, estado); 

            ps.setInt(2, idOrdenAtencion); 

            return ps.executeUpdate() == 1; 

        } catch (SQLException e) { 

            throw new DatosException("Error al actualizar orden", e); 

        } 

    } 

} 