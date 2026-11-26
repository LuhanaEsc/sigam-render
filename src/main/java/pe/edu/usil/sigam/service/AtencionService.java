package pe.edu.usil.sigam.service;

import java.util.List; 

import pe.edu.usil.sigam.bean.BeanAtencion; 

import pe.edu.usil.sigam.bean.BeanDiagnostico; 

import pe.edu.usil.sigam.bean.BeanHistoriaClinica; 

import pe.edu.usil.sigam.bean.BeanHistorialItem; 

import pe.edu.usil.sigam.bean.BeanPaciente; 

import pe.edu.usil.sigam.bean.BeanTriaje; 

import pe.edu.usil.sigam.dao.AtencionDAO; 

import pe.edu.usil.sigam.factoria.DAOFactory; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** SS04 – Consulta Médica: CUS08 Registrar atención y CUS09 Consultar historia clínica. */ 

public class AtencionService { 

    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 

  

    public BeanTriaje obtenerTriaje(int idOrdenAtencion) { 

        return fabrica.getTriajeDAO().buscarPorOrden(idOrdenAtencion); 

    } 

  

    /** ESC08-02: el código CIE-10 debe existir en el catálogo. */ 

    public BeanDiagnostico validarDiagnostico(String codigo) throws NegocioException { 

        BeanDiagnostico d = fabrica.getAtencionDAO().buscarDiagnostico(codigo); 

        if (d == null) throw new NegocioException("El código CIE-10 " + codigo + " no existe en el catálogo."); 

        return d; 

    } 

  

    /** ESC08-01: guarda la atención en la historia y marca la cita como Atendida (RN03, RN06, RN14). */ 

    public int registrar(String dni, BeanAtencion a, String codigoCie10) throws NegocioException { 

        if (a.getMotivoConsulta() == null || a.getMotivoConsulta().isBlank() 

                || a.getTratamiento() == null || a.getTratamiento().isBlank()) 

            throw new NegocioException("Complete el motivo de consulta y el tratamiento."); 

        BeanDiagnostico d = validarDiagnostico(codigoCie10); 

        BeanHistoriaClinica hc = obtenerHistoria(dni); 

        a.setIdDiagnostico(d.getIdDiagnostico()); 

        a.setIdHistoriaClinica(hc.getIdHistoriaClinica()); 

        AtencionDAO dao = fabrica.getAtencionDAO(); 

        int id = dao.agregar(a); 

        dao.marcarCitaAtendida(a.getIdOrdenAtencion()); 

        return id; 

    } 

  

    /** CUS09 – ESC09-01 / ESC09-02. */ 

    public List<BeanHistorialItem> consultarHistoria(String dni) throws NegocioException { 

        BeanHistoriaClinica hc = obtenerHistoria(dni); 

        return fabrica.getAtencionDAO().listarHistorial(hc.getIdHistoriaClinica()); 

    } 

  

    private BeanHistoriaClinica obtenerHistoria(String dni) throws NegocioException { 

        BeanPaciente p = fabrica.getPacienteDAO().buscarPorDNI(dni); 

        if (p == null) throw new NegocioException("No existe un paciente con DNI " + dni + ". Regístrelo en admisión."); 

        return fabrica.getAtencionDAO().buscarHistoria(p.getIdPaciente()); 

    } 

} 