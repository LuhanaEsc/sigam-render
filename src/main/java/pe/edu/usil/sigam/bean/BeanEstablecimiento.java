package pe.edu.usil.sigam.bean;

import java.io.Serializable; 

  

public class BeanEstablecimiento implements Serializable { 

    private static final long serialVersionUID = 1L; 

    private int idEstablecimiento; 

    private String codigo; 

    private String nombre; 

    private String direccion; 

    private String tipoEstablecimiento; 

  

    public BeanEstablecimiento() { } 

  

    public int getIdEstablecimiento() { return idEstablecimiento; } 

    public void setIdEstablecimiento(int idEstablecimiento) { this.idEstablecimiento = idEstablecimiento; } 

  

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTipoEstablecimiento() { return tipoEstablecimiento; }
    public void setTipoEstablecimiento(String tipoEstablecimiento) { this.tipoEstablecimiento = tipoEstablecimiento; }
    

} 