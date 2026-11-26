package pe.edu.usil.sigam.bean;

import java.io.Serializable; 

import java.time.*; 

  

public class BeanHistorialItem implements Serializable { 

    private static final long serialVersionUID = 1L; 

    private LocalDateTime fecha; 

    private String tipo; 

    private String resumen; 

    private String detalle; 

  

    public BeanHistorialItem() { } 
    public LocalDateTime getFecha() { return fecha; } 

    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; } 
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getResumen() { return resumen; }
    public void setResumen(String resumen) { this.resumen = resumen; }

    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) { this.detalle = detalle; }
    
} 