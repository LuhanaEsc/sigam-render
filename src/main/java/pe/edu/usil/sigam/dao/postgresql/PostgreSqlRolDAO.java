package pe.edu.usil.sigam.dao.postgresql;

import java.sql.*; 

import java.util.ArrayList; 

import java.util.List; 

import pe.edu.usil.sigam.bean.BeanRol; 

import pe.edu.usil.sigam.dao.RolDAO; 

import pe.edu.usil.sigam.util.ConexionBD; 

import pe.edu.usil.sigam.util.DatosException; 

  

public class PostgreSqlRolDAO implements RolDAO { 

  

    @Override 

    public List<BeanRol> listar() { 

        List<BeanRol> lista = new ArrayList<>(); 

        try (Connection cn = ConexionBD.getConexion(); 

             PreparedStatement ps = cn.prepareStatement("SELECT * FROM rol ORDER BY nombre"); 

             ResultSet rs = ps.executeQuery()) { 

            while (rs.next()) lista.add(mapear(rs)); 

            return lista; 

        } catch (SQLException e) { 

            throw new DatosException("Error al listar roles", e); 

        } 

    } 

  

    @Override 

    public BeanRol buscar(int idRol) { 

        try (Connection cn = ConexionBD.getConexion(); 

             PreparedStatement ps = cn.prepareStatement("SELECT * FROM rol WHERE id_rol = ?")) { 

            ps.setInt(1, idRol); 

            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; } 

        } catch (SQLException e) { 

            throw new DatosException("Error al buscar rol", e); 

        } 

    } 

  

    private BeanRol mapear(ResultSet rs) throws SQLException { 

        BeanRol r = new BeanRol(); 

        r.setIdRol(rs.getInt("id_rol")); 

        r.setCodigoRol(rs.getString("codigo_rol")); 

        r.setNombre(rs.getString("nombre")); 

        r.setDescripcion(rs.getString("descripcion")); 

        return r; 

    } 

} 