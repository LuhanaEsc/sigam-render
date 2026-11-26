package pe.edu.usil.sigam.bean;
import java.io.Serializable; 

  

public class BeanUsuario implements Serializable { 

    private static final long serialVersionUID = 1L; 

    private int idUsuario; 

    private String codigoUsuario; 

    private String dni; 

    private String nombres; 

    private String apellidos; 

    private String clave; 

    private String estado; 

    private int idRol; 

    private String nombreRol; 

  

    public BeanUsuario() { } 

  

    public int getIdUsuario() { return idUsuario; } 

    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; } 

  

    public String getCodigoUsuario() { return codigoUsuario; }
    public void setCodigoUsuario(String codigoUsuario) { this.codigoUsuario = codigoUsuario; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getIdRol() { return idRol; }
    public void setIdRol(int idRol) { this.idRol = idRol; }

    public String getNombreRol() { return nombreRol; }
    public void setNombreRol(String nombreRol) { this.nombreRol = nombreRol; }

} 