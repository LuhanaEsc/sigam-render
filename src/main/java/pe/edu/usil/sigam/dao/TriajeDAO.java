package pe.edu.usil.sigam.dao;
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanOrdenAtencion; 
import pe.edu.usil.sigam.bean.BeanTriaje; 

public interface TriajeDAO { 
    List<BeanOrdenAtencion> listarCola(); 
    int agregar(BeanTriaje triaje); 
    BeanTriaje buscarPorOrden(int idOrdenAtencion); 
} 