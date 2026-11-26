package pe.edu.usil.sigam.dao;
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanCita; 

public interface CitaDAO { 
    int agregar(BeanCita cita); 
    BeanCita buscar(int idCita); 
    List<BeanCita> buscarVigentesPorPaciente(int idPaciente); 
    BeanCita buscarCitaDelDia(int idPaciente); 
    boolean actualizarProgramacion(int idCita, int idProgramacion); 
    boolean cambiarEstado(int idCita, String estado); 
} 