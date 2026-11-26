package pe.edu.usil.sigam.service;

import java.io.IOException; 

import java.nio.file.Files; 

import java.nio.file.Path; 

import java.time.LocalDate; 

import java.util.List; 

import pe.edu.usil.sigam.bean.BeanEstablecimiento; 

import pe.edu.usil.sigam.bean.BeanReferencia; 

import pe.edu.usil.sigam.dao.ReferenciaDAO; 

import pe.edu.usil.sigam.factoria.DAOFactory; 

import pe.edu.usil.sigam.util.GeneradorPDF; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** SS05 – Referencia Médica: CUS10 Emitir referencia. */ 

public class ReferenciaService { 

    private static final Path CARPETA_PDF = 

        Path.of(System.getenv().getOrDefault("SIGAM_PDF_DIR", "/var/sigam/referencias")); 

    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 

  

    public List<BeanEstablecimiento> listarEstablecimientos() { 

        return fabrica.getReferenciaDAO().listarEstablecimientos(); 

    } 

  

    /** ESC10-02. */ 

    public void validarMotivo(String motivo) throws NegocioException { 

        if (motivo == null || motivo.isBlank()) throw new NegocioException("Ingrese el motivo de la referencia."); 

        if (motivo.length() > 500) throw new NegocioException("El motivo no debe superar 500 caracteres."); 

    } 

  

    /** ESC10-01: guarda la referencia vinculada a la atención y genera su PDF (RN15). */ 

    public BeanReferencia emitir(int idAtencion, int idEstablecimiento, String motivo) throws NegocioException { 

        validarMotivo(motivo); 

        ReferenciaDAO dao = fabrica.getReferenciaDAO(); 

        BeanEstablecimiento destino = dao.buscarEstablecimiento(idEstablecimiento); 

        if (destino == null) throw new NegocioException("Seleccione un establecimiento de destino."); 

        BeanReferencia r = new BeanReferencia(); 

        r.setIdAtencion(idAtencion); 

        r.setIdEstablecimiento(idEstablecimiento); 

        r.setMotivo(motivo); 

        r.setFecha(LocalDate.now()); 

        r.setEstado("Emitida"); 

        r.setIdReferencia(dao.agregar(r)); 

        r.setDocumentoPdf(generarPDF(r, destino)); 

        dao.actualizarDocumento(r.getIdReferencia(), r.getDocumentoPdf()); 

        return r; 

    } 

  

    public String generarPDF(BeanReferencia r, BeanEstablecimiento destino) { 

        byte[] pdf = GeneradorPDF.generar("Referencia N. " + r.getIdReferencia() + " - CS La Molina", List.of( 

            "Fecha: " + r.getFecha(), 

            "Establecimiento de destino: " + destino.getNombre(), 

            "Motivo: " + r.getMotivo())); 

        try { 

            Files.createDirectories(CARPETA_PDF); 

            Path archivo = CARPETA_PDF.resolve("referencia_" + r.getIdReferencia() + ".pdf"); 

            Files.write(archivo, pdf); 

            return archivo.toString(); 

        } catch (IOException e) { 

            throw new IllegalStateException("No se pudo guardar el PDF", e); 

        } 

    } 

} 