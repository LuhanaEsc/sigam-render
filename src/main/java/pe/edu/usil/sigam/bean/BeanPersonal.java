package pe.edu.usil.sigam.bean;
import java.io.Serializable; 

  

public class BeanPersonal implements Serializable { 

    private static final long serialVersionUID = 1L; 

    private int idUsuario; 

    private String tipoPersonal; 

    private String numeroColegiatura; 

    private String turno; 

    private String cargo; 

  

    public BeanPersonal() { } 

  

    public int getIdUsuario() { return idUsuario; } 

    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; } 

  

    public String getTipoPersonal() { return tipoPersonal; }
    public void setTipoPersonal(String tipoPersonal) { this.tipoPersonal = tipoPersonal; }

    public String getNumeroColegiatura() { return numeroColegiatura; }
    public void setNumeroColegiatura(String numeroColegiatura) { this.numeroColegiatura = numeroColegiatura; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

} 