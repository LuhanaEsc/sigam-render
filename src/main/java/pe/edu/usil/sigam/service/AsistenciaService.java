package pe.edu.usil.sigam.service;

import pe.edu.usil.sigam.bean.BeanCita; 

import pe.edu.usil.sigam.bean.BeanOrdenAtencion; 

import pe.edu.usil.sigam.bean.BeanPaciente; 

import pe.edu.usil.sigam.dao.OrdenAtencionDAO; 

import pe.edu.usil.sigam.factoria.DAOFactory; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** SS02 – Gestión de Citas: CUS15 Confirmar asistencia. */ 

public class AsistenciaService { 

    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 

  

    /** ESC15-02: si no hay cita vigente hoy, se informa para atender sin cita. */ 

    public BeanCita buscarCitaDelDia(String dni) throws NegocioException { 

        BeanPaciente p = fabrica.getPacienteDAO().buscarPorDNI(dni); 

        if (p == null) throw new NegocioException("Paciente no registrado."); 

        BeanCita cita = fabrica.getCitaDAO().buscarCitaDelDia(p.getIdPaciente()); 

        if (cita == null) 

            throw new NegocioException("El paciente no tiene cita vigente para hoy. Gestione la atención sin cita."); 

        return cita; 

    } 

  

    /** ESC15-01: genera la orden de atención y su ticket (RN03, RN16). */ 

    public BeanOrdenAtencion confirmarAsistencia(String dni) throws NegocioException { 

        BeanCita cita = buscarCitaDelDia(dni); 

        OrdenAtencionDAO dao = fabrica.getOrdenAtencionDAO(); 

        BeanOrdenAtencion orden = new BeanOrdenAtencion(); 

        orden.setIdPaciente(cita.getIdPaciente()); 

        orden.setIdCita(cita.getIdCita()); 

        orden.setOrigen("Con cita"); 

        orden.setNumeroTicket(dao.siguienteTicket()); 

        orden.setIdOrdenAtencion(dao.agregar(orden)); 

        orden.setEstado("En espera"); 

        return orden; 

    } 

} 