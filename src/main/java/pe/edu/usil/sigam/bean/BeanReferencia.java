package pe.edu.usil.sigam.bean;

import java.io.Serializable; 

import java.time.*; 

  

public class BeanReferencia implements Serializable { 

    private static final long serialVersionUID = 1L; 

    private int idReferencia; 

    private int idAtencion; 

    private int idEstablecimiento; 

    private LocalDate fecha; 

    private String motivo; 

    private String estado; 

    private String documentoPdf; 

  

    public BeanReferencia() { } 

  

    public int getIdReferencia() { return idReferencia; } 

    public void setIdReferencia(int idReferencia) { this.idReferencia = idReferencia; } 

  

    public int getIdAtencion() { return idAtencion; }
    public void setIdAtencion(int idAtencion) { this.idAtencion = idAtencion; }

    public int getIdEstablecimiento() { return idEstablecimiento; }
    public void setIdEstablecimiento(int idEstablecimiento) { this.idEstablecimiento = idEstablecimiento; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getDocumentoPdf() { return documentoPdf; }
    public void setDocumentoPdf(String documentoPdf) { this.documentoPdf = documentoPdf; }

} 