package pe.edu.usil.sigam.dao;
import pe.edu.usil.sigam.bean.BeanPaciente; 

public interface PacienteDAO { 
    BeanPaciente buscarPorDNI(String dni); 
    int agregar(BeanPaciente paciente); 
    boolean actualizar(BeanPaciente paciente); 
} 