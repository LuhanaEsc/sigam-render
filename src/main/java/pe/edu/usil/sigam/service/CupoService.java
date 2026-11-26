package pe.edu.usil.sigam.service;
import java.time.DayOfWeek; 
import java.time.LocalDate; 
import pe.edu.usil.sigam.bean.BeanCupo; 
import pe.edu.usil.sigam.dao.CupoDAO; 
import pe.edu.usil.sigam.factoria.DAOFactory; 
import pe.edu.usil.sigam.util.NegocioException; 
  
/** SS02 – Gestión de Citas: CUS04 Programar cupos. */ 
public class CupoService { 
    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 
    public int agregar(BeanCupo cupo) throws NegocioException { 
        validarFecha(cupo.getFecha()); 
        validarCupos(cupo.getCuposProgramados()); 
        CupoDAO dao = fabrica.getCupoDAO(); 
        if (dao.buscarDuplicado(cupo)) 
            throw new NegocioException("Ya existe una programación para ese consultorio, fecha y turno."); 
        return dao.agregar(cupo); 
    } 
    public BeanCupo buscar(int idProgramacion) { 
        return fabrica.getCupoDAO().buscar(idProgramacion); 
    } 

    /** ESC04-03: no se puede bajar de las citas ya asignadas (RN10). */ 
    public boolean actualizar(int idProgramacion, int nuevosCupos) throws NegocioException { 
        validarCupos(nuevosCupos); 
        CupoDAO dao = fabrica.getCupoDAO(); 
        BeanCupo cupo = dao.buscar(idProgramacion); 
        if (cupo == null) throw new NegocioException("Programación no encontrada."); 
        int asignadas = dao.contarCitasAsignadas(idProgramacion); 
        if (nuevosCupos < asignadas) 
            throw new NegocioException("No puede programar menos de " + asignadas + " cupos (citas asignadas)."); 
        cupo.setCuposProgramados(nuevosCupos); 
        return dao.actualizar(cupo); 
    } 

    /** ESC04-02: solo fechas futuras de lunes a sábado (RN09, RN11). */ 
    public void validarFecha(LocalDate fecha) throws NegocioException { 
        if (fecha == null || fecha.isBefore(LocalDate.now())) 
            throw new NegocioException("La fecha debe ser actual o futura."); 
        if (fecha.getDayOfWeek() == DayOfWeek.SUNDAY) 
            throw new NegocioException("El centro atiende de lunes a sábado."); 
    } 

    private void validarCupos(int cupos) throws NegocioException { 
        if (cupos < 0) throw new NegocioException("La cantidad de cupos no puede ser negativa."); 
    } 
} 