package pe.edu.usil.sigam.dao.postgresql;
import java.sql.*; 
import java.util.ArrayList; 
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanEstablecimiento; 
import pe.edu.usil.sigam.bean.BeanReferencia; 
import pe.edu.usil.sigam.dao.ReferenciaDAO; 
import pe.edu.usil.sigam.util.ConexionBD; 
import pe.edu.usil.sigam.util.DatosException; 

public class PostgreSqlReferenciaDAO implements ReferenciaDAO { 
    @Override 

    public List<BeanEstablecimiento> listarEstablecimientos() { 

        String sql = "SELECT * FROM establecimiento_salud ORDER BY nombre"; 

        List<BeanEstablecimiento> lista = new ArrayList<>(); 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql); 

             ResultSet rs = ps.executeQuery()) { 

            while (rs.next()) lista.add(mapear(rs)); 

            return lista; 

        } catch (SQLException e) { 

            throw new DatosException("Error al listar establecimientos", e); 

        } 

    } 

  

    @Override 

    public BeanEstablecimiento buscarEstablecimiento(int id) { 

        String sql = "SELECT * FROM establecimiento_salud WHERE id_establecimiento = ?"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setInt(1, id); 

            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; } 

        } catch (SQLException e) { 

            throw new DatosException("Error al buscar establecimiento", e); 

        } 

    } 

  

    @Override 

    public int agregar(BeanReferencia r) { 

        String sql = "INSERT INTO referencia_medica (id_atencion, id_establecimiento, fecha, motivo, estado) " 

                   + "VALUES (?,?,CURRENT_DATE,?,'Emitida') RETURNING id_referencia"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setInt(1, r.getIdAtencion()); 

            ps.setInt(2, r.getIdEstablecimiento()); 

            ps.setString(3, r.getMotivo()); 

            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); } 

        } catch (SQLException e) { 

            throw new DatosException("Error al registrar referencia", e); 

        } 

    } 

  

    @Override 

    public boolean actualizarDocumento(int idReferencia, String rutaPdf) { 

        String sql = "UPDATE referencia_medica SET documento_pdf = ? WHERE id_referencia = ?"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setString(1, rutaPdf); 

            ps.setInt(2, idReferencia); 

            return ps.executeUpdate() == 1; 

        } catch (SQLException e) { 

            throw new DatosException("Error al guardar el PDF", e); 

        } 

    } 

  

    private BeanEstablecimiento mapear(ResultSet rs) throws SQLException { 

        BeanEstablecimiento e = new BeanEstablecimiento(); 

        e.setIdEstablecimiento(rs.getInt("id_establecimiento")); 

        e.setCodigo(rs.getString("codigo")); 

        e.setNombre(rs.getString("nombre")); 

        e.setDireccion(rs.getString("direccion")); 

        e.setTipoEstablecimiento(rs.getString("tipo_establecimiento")); 

        return e; 

    } 

} 