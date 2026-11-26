package pe.edu.usil.sigam.bean;
import java.io.Serializable; 
import java.time.*; 

public class BeanAtencion implements Serializable { 
    private static final long serialVersionUID = 1L; 
    private int idAtencion; 
    private int idOrdenAtencion; 
    private int idHistoriaClinica; 
    private int idMedico; 
    private int idDiagnostico; 
    private LocalDate fecha; 
    private String motivoConsulta; 
    private String tratamiento; 
    private String indicaciones; 

    public BeanAtencion() { }
    public int getIdAtencion() { return idAtencion; } 
    public void setIdAtencion(int idAtencion) { this.idAtencion = idAtencion; } 
    public int getIdOrdenAtencion() { return idOrdenAtencion; }
    public void setIdOrdenAtencion(int idOrdenAtencion) { this.idOrdenAtencion = idOrdenAtencion; }
    public int getIdHistoriaClinica() { return idHistoriaClinica; }
    public void setIdHistoriaClinica(int idHistoriaClinica) { this.idHistoriaClinica = idHistoriaClinica; }
    public int getIdMedico() { return idMedico; }
    public void setIdMedico(int idMedico) { this.idMedico = idMedico; }
    public int getIdDiagnostico() { return idDiagnostico; }
    public void setIdDiagnostico(int idDiagnostico) { this.idDiagnostico = idDiagnostico; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getMotivoConsulta() { return motivoConsulta; }
    public void setMotivoConsulta(String motivoConsulta) { this.motivoConsulta = motivoConsulta; }
    public String getTratamiento() { return tratamiento; }
    public void setTratamiento(String tratamiento) { this.tratamiento = tratamiento; }
    public String getIndicaciones() { return indicaciones; }
    public void setIndicaciones(String indicaciones) { this.indicaciones = indicaciones; }
} 