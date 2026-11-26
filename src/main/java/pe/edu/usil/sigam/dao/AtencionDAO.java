package pe.edu.usil.sigam.dao;
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanAtencion; 
import pe.edu.usil.sigam.bean.BeanDiagnostico; 
import pe.edu.usil.sigam.bean.BeanHistoriaClinica; 
import pe.edu.usil.sigam.bean.BeanHistorialItem; 

public interface AtencionDAO { 
    BeanDiagnostico buscarDiagnostico(String codigo); 
    BeanHistoriaClinica buscarHistoria(int idPaciente); 
    int agregar(BeanAtencion atencion); 
    boolean marcarCitaAtendida(int idOrdenAtencion); 
    List<BeanHistorialItem> listarHistorial(int idHistoriaClinica); 
} 