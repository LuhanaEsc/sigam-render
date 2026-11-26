package pe.edu.usil.sigam.bean; 
import java.io.Serializable; 
import java.time.*; 

public class BeanPaciente implements Serializable { 
    private static final long serialVersionUID = 1L; 
    private int idPaciente; 
    private String dni; 
    private String nombres; 
    private String apellidos; 
    private LocalDate fechaNacimiento; 
    private String sexo; 
    private String telefono; 
    private String correo; 
    private String direccion; 
    private String condicionSis; 
    private String estadoValidacion; 

    public BeanPaciente() { } 

    public int getIdPaciente() { return idPaciente; } 
    public void setIdPaciente(int idPaciente) { this.idPaciente = idPaciente; } 

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCondicionSis() { return condicionSis; }
    public void setCondicionSis(String condicionSis) { this.condicionSis = condicionSis; }

    public String getEstadoValidacion() { return estadoValidacion; }
    public void setEstadoValidacion(String estadoValidacion) { this.estadoValidacion = estadoValidacion; }
} 