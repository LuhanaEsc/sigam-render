package pe.edu.usil.sigam.dao.postgresql;

import java.sql.*; 

import java.util.ArrayList; 

import java.util.List; 

import pe.edu.usil.sigam.bean.BeanAtencion; 

import pe.edu.usil.sigam.bean.BeanDiagnostico; 

import pe.edu.usil.sigam.bean.BeanHistoriaClinica; 

import pe.edu.usil.sigam.bean.BeanHistorialItem; 

import pe.edu.usil.sigam.dao.AtencionDAO; 

import pe.edu.usil.sigam.util.ConexionBD; 

import pe.edu.usil.sigam.util.DatosException; 

  

public class PostgreSqlAtencionDAO implements AtencionDAO { 

  

    @Override 

    public BeanDiagnostico buscarDiagnostico(String codigo) { 

        String sql = "SELECT * FROM diagnostico_cie10 WHERE codigo = ?"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setString(1, codigo); 

            try (ResultSet rs = ps.executeQuery()) { 

                if (!rs.next()) return null; 

                BeanDiagnostico d = new BeanDiagnostico(); 

                d.setIdDiagnostico(rs.getInt("id_diagnostico")); 

                d.setCodigo(rs.getString("codigo")); 

                d.setDescripcion(rs.getString("descripcion")); 

                return d; 

            } 

        } catch (SQLException e) { 

            throw new DatosException("Error al buscar diagnóstico", e); 

        } 

    } 

  

    @Override 

    public BeanHistoriaClinica buscarHistoria(int idPaciente) { 

        String sql = "SELECT * FROM historia_clinica WHERE id_paciente = ?"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setInt(1, idPaciente); 

            try (ResultSet rs = ps.executeQuery()) { 

                if (!rs.next()) return null; 

                BeanHistoriaClinica h = new BeanHistoriaClinica(); 

                h.setIdHistoriaClinica(rs.getInt("id_historia_clinica")); 

                h.setIdPaciente(idPaciente); 

                h.setFechaApertura(rs.getDate("fecha_apertura").toLocalDate()); 

                h.setAntecedentes(rs.getString("antecedentes")); 

                return h; 

            } 

        } catch (SQLException e) { 

            throw new DatosException("Error al buscar historia clínica", e); 

        } 

    } 

  

    @Override 

    public int agregar(BeanAtencion a) { 

        String sql = "INSERT INTO registro_atencion_medica (id_orden_atencion, id_historia_clinica, id_medico, " 

                   + "id_diagnostico, fecha, motivo_consulta, tratamiento, indicaciones) " 

                   + "VALUES (?,?,?,?,CURRENT_DATE,?,?,?) RETURNING id_atencion"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setInt(1, a.getIdOrdenAtencion()); 

            ps.setInt(2, a.getIdHistoriaClinica()); 

            ps.setInt(3, a.getIdMedico()); 

            ps.setInt(4, a.getIdDiagnostico()); 

            ps.setString(5, a.getMotivoConsulta()); 

            ps.setString(6, a.getTratamiento()); 

            ps.setString(7, a.getIndicaciones()); 

            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); } 

        } catch (SQLException e) { 

            throw new DatosException("Error al registrar atención", e); 

        } 

    } 

  

    /** Cierra la orden y, si vino con cita, la marca como Atendida (RN06). */ 

    @Override 

    public boolean marcarCitaAtendida(int idOrdenAtencion) { 

        String sqlOrden = "UPDATE orden_atencion SET estado = 'Atendido' WHERE id_orden_atencion = ?"; 

        String sqlCita = "UPDATE cita_medica SET estado = 'Atendida' WHERE id_cita = " 

                       + "(SELECT id_cita FROM orden_atencion WHERE id_orden_atencion = ?)"; 

        try (Connection cn = ConexionBD.getConexion(); 

             PreparedStatement p1 = cn.prepareStatement(sqlOrden); 

             PreparedStatement p2 = cn.prepareStatement(sqlCita)) { 

            p1.setInt(1, idOrdenAtencion); 

            p2.setInt(1, idOrdenAtencion); 

            p1.executeUpdate(); 

            p2.executeUpdate(); 

            return true; 

        } catch (SQLException e) { 

            throw new DatosException("Error al cerrar la atención", e); 

        } 

    } 

  

    /** Línea de tiempo de la historia: atenciones, triajes y referencias (CUS09). */ 

    @Override 

    public List<BeanHistorialItem> listarHistorial(int idHistoriaClinica) { 

        String sql = 

            "SELECT a.fecha::timestamp AS fecha, 'Atención' AS tipo, d.codigo || ' ' || d.descripcion AS resumen, " 

          + "       a.motivo_consulta || ' / ' || a.tratamiento AS detalle " 

          + "FROM registro_atencion_medica a JOIN diagnostico_cie10 d ON d.id_diagnostico = a.id_diagnostico " 

          + "WHERE a.id_historia_clinica = ? " 

          + "UNION ALL " 

          + "SELECT t.fecha_hora, 'Triaje', 'Prioridad ' || t.prioridad, " 

          + "       'T ' || t.temperatura || ' °C, PA ' || t.presion_arterial " 

          + "FROM triaje t JOIN registro_atencion_medica a ON a.id_orden_atencion = t.id_orden_atencion " 

          + "WHERE a.id_historia_clinica = ? " 

          + "UNION ALL " 

          + "SELECT r.fecha::timestamp, 'Referencia', e.nombre, r.motivo " 

          + "FROM referencia_medica r JOIN registro_atencion_medica a ON a.id_atencion = r.id_atencion " 

          + "JOIN establecimiento_salud e ON e.id_establecimiento = r.id_establecimiento " 

          + "WHERE a.id_historia_clinica = ? " 

          + "ORDER BY 1 DESC"; 

        List<BeanHistorialItem> lista = new ArrayList<>(); 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            for (int i = 1; i <= 3; i++) ps.setInt(i, idHistoriaClinica); 

            try (ResultSet rs = ps.executeQuery()) { 

                while (rs.next()) { 

                    BeanHistorialItem it = new BeanHistorialItem(); 

                    it.setFecha(rs.getTimestamp(1).toLocalDateTime()); 

                    it.setTipo(rs.getString(2)); 

                    it.setResumen(rs.getString(3)); 

                    it.setDetalle(rs.getString(4)); 

                    lista.add(it); 

                } 

            } 

            return lista; 

        } catch (SQLException e) { 

            throw new DatosException("Error al consultar historia clínica", e); 

        } 

    } 

} 