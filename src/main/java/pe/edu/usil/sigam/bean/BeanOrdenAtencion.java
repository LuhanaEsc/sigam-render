package pe.edu.usil.sigam.bean;

import java.io.Serializable; 

import java.time.*; 

  

public class BeanOrdenAtencion implements Serializable { 

    private static final long serialVersionUID = 1L; 

    private int idOrdenAtencion; 

    private int idPaciente; 

    private Integer idCita; 

    private LocalDateTime fechaHora; 

    private String estado; 

    private int numeroTicket; 

    private String origen; 

  

    public BeanOrdenAtencion() { } 

  

    public int getIdOrdenAtencion() { return idOrdenAtencion; } 

    public void setIdOrdenAtencion(int idOrdenAtencion) { this.idOrdenAtencion = idOrdenAtencion; } 

  

    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; }

    public Integer getIdCita() { return idCita; }
    public void setIdCita(Integer idCita) { this.idCita = idCita; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getNumeroTicket() { return numeroTicket; }
    public void setNumeroTicket(int numeroTicket) { this.numeroTicket = numeroTicket; }

    public String getOrigen() { return origen; }
    public void setOrigen(String origen) { this.origen = origen; }

} 