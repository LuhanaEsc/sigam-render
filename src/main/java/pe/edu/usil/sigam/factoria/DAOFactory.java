package pe.edu.usil.sigam.factoria;

import pe.edu.usil.sigam.dao.*;

public abstract class DAOFactory {
    public static final int POSTGRESQL = 1;
    public abstract PacienteDAO getPacienteDAO();
    public abstract ReniecDAO getReniecDAO();
    public abstract SisDAO getSisDAO();
    public abstract CupoDAO getCupoDAO();
    public abstract CitaDAO getCitaDAO();
    public abstract OrdenAtencionDAO getOrdenAtencionDAO();
    public abstract TriajeDAO getTriajeDAO();
    public abstract AtencionDAO getAtencionDAO();
    public abstract ReferenciaDAO getReferenciaDAO();
    public abstract ReporteDAO getReporteDAO();
    public abstract UsuarioDAO getUsuarioDAO();
    public abstract RolDAO getRolDAO();
    public abstract PersonalDAO getPersonalDAO();

    public static DAOFactory getDAOFactory(int tipo) {
        switch (tipo) {
            case POSTGRESQL:
                return new PostgreSqlDAOFactory();
            default:
                throw new IllegalArgumentException("Tipo de base de datos no soportado: " + tipo);
        }
    }
}