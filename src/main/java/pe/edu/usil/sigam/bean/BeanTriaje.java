package pe.edu.usil.sigam.bean;
import java.io.Serializable; 
import java.time.*; 
import java.math.BigDecimal; 

public class BeanTriaje implements Serializable { 
    private static final long serialVersionUID = 1L; 
    private int idTriaje; 
    private int idOrdenAtencion; 
    private int idEnfermero; 
    private LocalDateTime fechaHora; 
    private BigDecimal temperatura; 
    private String presionArterial; 
    private int frecuenciaCardiaca; 
    private BigDecimal peso; 
    private BigDecimal talla; 
    private String sintomas; 
    private String prioridad; 
    
    public BeanTriaje() { } 
    public int getIdTriaje() { return idTriaje; } 
    public void setIdTriaje(int idTriaje) { this.idTriaje = idTriaje; } 
    public int getIdOrdenAtencion() { return idOrdenAtencion; }
    public void setIdOrdenAtencion(int idOrdenAtencion) { this.idOrdenAtencion = idOrdenAtencion; }
    public int getIdEnfermero() { return idEnfermero; }
    public void setIdEnfermero(int idEnfermero) { this.idEnfermero = idEnfermero; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public BigDecimal getTemperatura() { return temperatura; }
    public void setTemperatura(BigDecimal temperatura) { this.temperatura = temperatura; }
    public String getPresionArterial() { return presionArterial; }
    public void setPresionArterial(String presionArterial) { this.presionArterial = presionArterial; }
    public int getFrecuenciaCardiaca() { return frecuenciaCardiaca; }
    public void setFrecuenciaCardiaca(int frecuenciaCardiaca) { this.frecuenciaCardiaca = frecuenciaCardiaca; }
    public BigDecimal getPeso() { return peso; }
    public void setPeso(BigDecimal peso) { this.peso = peso; }
    public BigDecimal getTalla() { return talla; }
    public void setTalla(BigDecimal talla) { this.talla = talla; }
    public String getSintomas() { return sintomas; }
    public void setSintomas(String sintomas) { this.sintomas = sintomas; }
    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }
} 