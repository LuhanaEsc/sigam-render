package pe.edu.usil.sigam.bean;
import java.io.Serializable; 
import java.time.*; 

public class BeanHistoriaClinica implements Serializable { 
    private static final long serialVersionUID = 1L; 
    private int idHistoriaClinica; 
    private int idPaciente; 
    private LocalDate fechaApertura; 
    private String antecedentes; 

    public BeanHistoriaClinica() { } 
    public int getIdHistoriaClinica() { return idHistoriaClinica; } 
    public void setIdHistoriaClinica(int idHistoriaClinica) { this.idHistoriaClinica = idHistoriaClinica; } 
    public int getIdPaciente() { return idPaciente; }
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; }
    public LocalDate getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(LocalDate fechaApertura) { this.fechaApertura = fechaApertura; }
    public String getAntecedentes() { return antecedentes; }
    public void setAntecedentes(String antecedentes) { this.antecedentes = antecedentes; }
} 