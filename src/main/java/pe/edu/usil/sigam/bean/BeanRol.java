package pe.edu.usil.sigam.bean;
import java.io.Serializable; 

public class BeanRol implements Serializable { 

    private static final long serialVersionUID = 1L; 

    private int idRol; 

    private String codigoRol; 

    private String nombre; 

    private String descripcion; 

  

    public BeanRol() { } 

  

    public int getIdRol() { return idRol; } 

    public void setIdRol(int idRol) { this.idRol = idRol; } 

  

    public String getCodigoRol() { return codigoRol; }

    public void setCodigoRol(String codigoRol) { this.codigoRol = codigoRol; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

} 