package pe.edu.usil.sigam.bean;
import java.io.Serializable; 
import java.time.*; 
import java.math.BigDecimal; 

public class BeanCita implements Serializable { 
    private static final long serialVersionUID = 1L; 
    private int idCita; 
    private int idPaciente; 
    private int idProgramacion; 
    private LocalDateTime fechaRegistro; 
    private String estado; 
    private BigDecimal costo; 
    private LocalDate fecha; 
    private String turno; 

    public BeanCita() { }   
    public int getIdCita() { return idCita; } 
    public void setIdCita(int idCita) { this.idCita = idCita; } 
    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; }
    public int getIdProgramacion() { return idProgramacion; }
    public void setIdProgramacion(int idProgramacion) { this.idProgramacion = idProgramacion; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public BigDecimal getCosto() { return costo; }
    public void setCosto(BigDecimal costo) { this.costo = costo; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
} 