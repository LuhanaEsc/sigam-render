package pe.edu.usil.sigam.dao.postgresql;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import pe.edu.usil.sigam.bean.BeanPaciente;
import pe.edu.usil.sigam.dao.PacienteDAO;
import pe.edu.usil.sigam.util.ConexionBD;
import pe.edu.usil.sigam.util.NegocioException;

public class PostgreSqlPacienteDAO implements PacienteDAO {

    public BeanPaciente buscarPorOrdenAtencion(int idOrdenAtencion) throws NegocioException {
        String sql = "SELECT p.id_paciente, p.dni, p.nombres, p.apellidos, "
                   + "p.fecha_nacimiento, p.sexo, p.telefono, p.correo, "
                   + "p.direccion, p.condicion "
                   + "FROM orden_atencion o "
                   + "JOIN paciente p ON p.id_paciente = o.id_paciente "
                   + "WHERE o.id_orden_atencion = ?";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idOrdenAtencion);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return mapearPaciente(rs);
            }
        } catch (SQLException e) {
            throw new NegocioException("Error al consultar paciente por orden de atención #" + idOrdenAtencion + ": " + e.getMessage());
        }
    }

    @Override
    public BeanPaciente buscarPorDNI(String dni) {
        String sql = "SELECT id_paciente, dni, nombres, apellidos, fecha_nacimiento, "
                   + "sexo, telefono, correo, direccion, condicion "
                   + "FROM paciente WHERE dni = ?";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, dni);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return mapearPaciente(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar paciente por DNI " + dni + ": " + e.getMessage(), e);
        }
    }

    @Override
    public int agregar(BeanPaciente paciente) {
        String sql = "INSERT INTO paciente (dni, nombres, apellidos, fecha_nacimiento, "
                   + "sexo, telefono, correo, direccion, condicion) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, paciente.getDni());
            ps.setString(2, paciente.getNombres());
            ps.setString(3, paciente.getApellidos());
            ps.setDate(4, paciente.getFechaNacimiento() != null ? Date.valueOf(paciente.getFechaNacimiento()) : null);
            ps.setString(5, paciente.getSexo());
            ps.setString(6, paciente.getTelefono());
            ps.setString(7, paciente.getCorreo());
            ps.setString(8, paciente.getDireccion());
            ps.setString(9, paciente.getCondicion());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                return 0;
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int idGenerado = keys.getInt(1);
                    paciente.setIdPaciente(idGenerado);
                    return idGenerado;
                }
            }
            return filas;
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar paciente: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean actualizar(BeanPaciente paciente) {
        String sql = "UPDATE paciente SET nombres = ?, apellidos = ?, fecha_nacimiento = ?, "
                   + "sexo = ?, telefono = ?, correo = ?, direccion = ?, condicion = ? "
                   + "WHERE id_paciente = ? OR dni = ?";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, paciente.getNombres());
            ps.setString(2, paciente.getApellidos());
            ps.setDate(3, paciente.getFechaNacimiento() != null ? Date.valueOf(paciente.getFechaNacimiento()) : null);
            ps.setString(4, paciente.getSexo());
            ps.setString(5, paciente.getTelefono());
            ps.setString(6, paciente.getCorreo());
            ps.setString(7, paciente.getDireccion());
            ps.setString(8, paciente.getCondicion());
            ps.setInt(9, paciente.getIdPaciente());
            ps.setString(10, paciente.getDni());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar paciente: " + e.getMessage(), e);
        }
    }

    private BeanPaciente mapearPaciente(ResultSet rs) throws SQLException {
        BeanPaciente paciente = new BeanPaciente();
        paciente.setIdPaciente(rs.getInt("id_paciente"));
        paciente.setDni(rs.getString("dni"));
        paciente.setNombres(rs.getString("nombres"));
        paciente.setApellidos(rs.getString("apellidos"));

        Date fechaNac = rs.getDate("fecha_nacimiento");
        if (fechaNac != null) {
            paciente.setFechaNacimiento(fechaNac.toLocalDate());
        }

        paciente.setSexo(rs.getString("sexo"));
        paciente.setTelefono(rs.getString("telefono"));
        paciente.setCorreo(rs.getString("correo"));
        paciente.setDireccion(rs.getString("direccion"));
        paciente.setCondicion(rs.getString("condicion"));
        return paciente;
    }
}