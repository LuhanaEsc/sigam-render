package pe.edu.usil.sigam.dao;
import pe.edu.usil.sigam.bean.BeanPaciente; 

public interface ReniecDAO { 
    BeanPaciente consultarIdentidad(String dni); 

} 