package pe.edu.usil.sigam.factoria;
import pe.edu.usil.sigam.dao.*;
import pe.edu.usil.sigam.dao.postgresql.*;
import pe.edu.usil.sigam.dao.ws.ReniecWSDAO;
import pe.edu.usil.sigam.dao.ws.SisWSDAO;

public class PostgreSqlDAOFactory extends DAOFactory {
    @Override public PacienteDAO getPacienteDAO() { return new PostgreSqlPacienteDAO(); }
    @Override public ReniecDAO getReniecDAO() { return new ReniecWSDAO(); }
    @Override public SisDAO getSisDAO() { return new SisWSDAO(); }
    @Override public CupoDAO getCupoDAO() { return new PostgreSqlCupoDAO(); }
    @Override public CitaDAO getCitaDAO() { return new PostgreSqlCitaDAO(); }
    @Override public OrdenAtencionDAO getOrdenAtencionDAO() { return new PostgreSqlOrdenAtencionDAO(); }
    @Override public TriajeDAO getTriajeDAO() { return new PostgreSqlTriajeDAO(); }
    @Override public AtencionDAO getAtencionDAO() { return new PostgreSqlAtencionDAO(); }
    @Override public ReferenciaDAO getReferenciaDAO() { return new PostgreSqlReferenciaDAO(); }
    @Override public ReporteDAO getReporteDAO() { return new PostgreSqlReporteDAO(); }
    @Override public UsuarioDAO getUsuarioDAO() { return new PostgreSqlUsuarioDAO(); }
    @Override public RolDAO getRolDAO() { return new PostgreSqlRolDAO(); }
    @Override public PersonalDAO getPersonalDAO() { return new PostgreSqlPersonalDAO(); }
}