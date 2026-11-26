package pe.edu.usil.sigam.dao;
import java.time.LocalDate; 
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanCupo; 

public interface CupoDAO { 
    boolean buscarDuplicado(BeanCupo cupo); 
    int agregar(BeanCupo cupo); 
    BeanCupo buscar(int idProgramacion); 
    int contarCitasAsignadas(int idProgramacion); 
    boolean actualizar(BeanCupo cupo); 
    List<BeanCupo> listarCupos(LocalDate desde, LocalDate hasta); 
    boolean verificarCupo(int idProgramacion); 
} 