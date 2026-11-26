package pe.edu.usil.sigam.bean;
import java.io.Serializable; 
import java.time.*; 

public class BeanCupo implements Serializable { 
    private static final long serialVersionUID = 1L; 
    private int idProgramacion; 
    private int idConsultorio; 
    private int idMedico; 
    private LocalDate fecha; 
    private String turno; 
    private int cuposProgramados; 
    private int citasAsignadas; 

    public BeanCupo() { } 
    public int getIdProgramacion() { return idProgramacion; } 
    public void setIdProgramacion(int idProgramacion) { this.idProgramacion = idProgramacion; } 
    public int getIdConsultorio() { return idConsultorio; }
    public void setIdConsultorio(int idConsultorio) { this.idConsultorio = idConsultorio; }
    public int getIdMedico() { return idMedico; }
    public void setIdMedico(int idMedico) { this.idMedico = idMedico; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
    public int getCuposProgramados() { return cuposProgramados; }
    public void setCuposProgramados(int cuposProgramados) { this.cuposProgramados = cuposProgramados; }
    public int getCitasAsignadas() { return citasAsignadas; }
    public void setCitasAsignadas(int citasAsignadas) { this.citasAsignadas = citasAsignadas; }
} 