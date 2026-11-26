package pe.edu.usil.sigam.dao.postgresql;

import java.sql.*; 

import pe.edu.usil.sigam.bean.BeanUsuario; 

import pe.edu.usil.sigam.dao.UsuarioDAO; 

import pe.edu.usil.sigam.util.ConexionBD; 

import pe.edu.usil.sigam.util.DatosException; 

  

public class PostgreSqlUsuarioDAO implements UsuarioDAO { 

  

    @Override 

    public BeanUsuario buscarPorCodigo(String codigoUsuario) { 

        String sql = "SELECT u.*, r.nombre AS nombre_rol FROM usuario u JOIN rol r ON r.id_rol = u.id_rol " 

                   + "WHERE u.codigo_usuario = ?"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setString(1, codigoUsuario); 

            try (ResultSet rs = ps.executeQuery()) { 

                if (!rs.next()) return null; 

                BeanUsuario u = new BeanUsuario(); 

                u.setIdUsuario(rs.getInt("id_usuario")); 

                u.setCodigoUsuario(rs.getString("codigo_usuario")); 

                u.setDni(rs.getString("dni")); 

                u.setNombres(rs.getString("nombres")); 

                u.setApellidos(rs.getString("apellidos")); 

                u.setClave(rs.getString("clave")); 

                u.setEstado(rs.getString("estado")); 

                u.setIdRol(rs.getInt("id_rol")); 

                u.setNombreRol(rs.getString("nombre_rol")); 

                return u; 

            } 

        } catch (SQLException e) { 

            throw new DatosException("Error al buscar usuario", e); 

        } 

    } 

  

    @Override 

    public boolean verificarCodigoUnico(String codigoUsuario) { 

        return buscarPorCodigo(codigoUsuario) == null; 

    } 

  

    @Override 

    public int agregar(BeanUsuario u) { 

        String sql = "INSERT INTO usuario (codigo_usuario, dni, nombres, apellidos, clave, estado, id_rol) " 

                   + "VALUES (?,?,?,?,?,'Activo',?) RETURNING id_usuario"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setString(1, u.getCodigoUsuario()); 

            ps.setString(2, u.getDni()); 

            ps.setString(3, u.getNombres()); 

            ps.setString(4, u.getApellidos()); 

            ps.setString(5, u.getClave());          // ya cifrada por UsuarioService 

            ps.setInt(6, u.getIdRol()); 

            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); } 

        } catch (SQLException e) { 

            throw new DatosException("Error al registrar usuario", e); 

        } 

    } 

  

    /** Registra la sesión con su token y expiración (RNF12). */ 

    @Override 

    public int registrarSesion(int idUsuario, String jti, String ipOrigen, int minutosExpiracion) { 

        String sql = "INSERT INTO sesion_usuario (id_usuario, jti, fecha_inicio, fecha_expiracion, ip_origen, estado) " 

                   + "VALUES (?,?,CURRENT_TIMESTAMP, CURRENT_TIMESTAMP + make_interval(mins => ?),?,'Activa') " 

                   + "RETURNING id_sesion"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setInt(1, idUsuario); 

            ps.setString(2, jti); 

            ps.setInt(3, minutosExpiracion); 

            ps.setString(4, ipOrigen); 

            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); } 

        } catch (SQLException e) { 

            throw new DatosException("Error al registrar sesión", e); 

        } 

    } 

} 