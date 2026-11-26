package pe.edu.usil.sigam.service;

import java.time.LocalDate; 

import java.time.LocalDateTime; 

import java.util.List; 

import pe.edu.usil.sigam.bean.BeanReporte; 

import pe.edu.usil.sigam.dao.ReporteDAO; 

import pe.edu.usil.sigam.factoria.DAOFactory; 

import pe.edu.usil.sigam.util.GeneradorPDF; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** SS06 – Reportes: CUS11 Generar reportes. */ 

public class ReporteService { 

    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 

  

    /** ESC11-02. */ 

    public void validarRango(LocalDate desde, LocalDate hasta) throws NegocioException { 

        if (desde == null || hasta == null) throw new NegocioException("Ingrese ambas fechas."); 

        if (desde.isAfter(hasta)) throw new NegocioException("La fecha inicial no puede ser posterior a la final."); 

    } 

  

    /** ESC11-01. */ 

    public BeanReporte generarReporte(LocalDate desde, LocalDate hasta) throws NegocioException { 

        validarRango(desde, hasta); 

        ReporteDAO dao = fabrica.getReporteDAO(); 

        BeanReporte r = new BeanReporte(); 

        r.setFechaDesde(desde); 

        r.setFechaHasta(hasta); 

        r.setFechaGeneracion(LocalDateTime.now()); 

        r.setTotalCitas(dao.contarCitas(desde, hasta)); 

        r.setTotalInasistencias(dao.contarInasistencias(desde, hasta)); 

        r.setCuposProgramados(dao.sumarCuposProgramados(desde, hasta)); 

        r.setCuposUsados(dao.contarCuposUsados(desde, hasta)); 

        r.setTotalReferencias(dao.contarReferencias(desde, hasta)); 

        return r; 

    } 

  

    public byte[] exportarPDF(BeanReporte r) { 

        return GeneradorPDF.generar("Reporte de gestion " + r.getFechaDesde() + " al " + r.getFechaHasta(), List.of( 

            "Citas registradas: " + r.getTotalCitas(), 

            "Inasistencias: " + r.getTotalInasistencias(), 

            "Cupos usados: " + r.getCuposUsados() + " de " + r.getCuposProgramados(), 

            "Referencias emitidas: " + r.getTotalReferencias(), 

            "Generado: " + r.getFechaGeneracion())); 

    } 

} 