package pe.edu.usil.sigam.bean;
import java.io.Serializable; 

public class BeanDiagnostico implements Serializable { 
    private static final long serialVersionUID = 1L; 
    private int idDiagnostico; 
    private String codigo; 
    private String descripcion; 

    public BeanDiagnostico() { } 

    public int getIdDiagnostico() { return idDiagnostico; }
    public void setIdDiagnostico(int idDiagnostico) { this.idDiagnostico = idDiagnostico; }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

} 