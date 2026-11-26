package pe.edu.usil.sigam.dao.postgresql;

import java.sql.*; 

import pe.edu.usil.sigam.bean.BeanPersonal; 

import pe.edu.usil.sigam.dao.PersonalDAO; 

import pe.edu.usil.sigam.util.ConexionBD; 

import pe.edu.usil.sigam.util.DatosException; 

  

/** Guarda el perfil en la tabla de especialización que corresponde al tipo de personal. */ 

public class PostgreSqlPersonalDAO implements PersonalDAO { 

  

    @Override 

    public boolean verificarPerfilRegistrado(int idUsuario) { 

        String sql = "SELECT 1 FROM medico WHERE id_usuario = ? UNION ALL " 

                   + "SELECT 1 FROM enfermero WHERE id_usuario = ? UNION ALL " 

                   + "SELECT 1 FROM personal_admision WHERE id_usuario = ? UNION ALL " 

                   + "SELECT 1 FROM administrador WHERE id_usuario = ?"; 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            for (int i = 1; i <= 4; i++) ps.setInt(i, idUsuario); 

            try (ResultSet rs = ps.executeQuery()) { return rs.next(); } 

        } catch (SQLException e) { 

            throw new DatosException("Error al verificar perfil", e); 

        } 

    } 

  

    @Override 

    public boolean agregar(BeanPersonal p) { 

        String sql; 

        String valor; 

        switch (p.getTipoPersonal()) { 

            case "Medico":           sql = "INSERT INTO medico (id_usuario, numero_cmp) VALUES (?,?)"; 

                                     valor = p.getNumeroColegiatura(); break; 

            case "Enfermero":        sql = "INSERT INTO enfermero (id_usuario, numero_cep) VALUES (?,?)"; 

                                     valor = p.getNumeroColegiatura(); break; 

            case "PersonalAdmision": sql = "INSERT INTO personal_admision (id_usuario, turno) VALUES (?,?)"; 

                                     valor = p.getTurno(); break; 

            case "Administrador":    sql = "INSERT INTO administrador (id_usuario, cargo) VALUES (?,?)"; 

                                     valor = p.getCargo(); break; 

            default: throw new IllegalArgumentException("Tipo de personal no válido"); 

        } 

        try (Connection cn = ConexionBD.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)) { 

            ps.setInt(1, p.getIdUsuario()); 

            ps.setString(2, valor); 

            return ps.executeUpdate() == 1; 

        } catch (SQLException e) { 

            throw new DatosException("Error al registrar perfil", e); 

        } 

    } 

} 