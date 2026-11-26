package pe.edu.usil.sigam.service;
import java.math.BigDecimal; 
import java.time.LocalDate; 
import java.util.List; 
import java.util.stream.Collectors; 
import pe.edu.usil.sigam.bean.BeanCita; 
import pe.edu.usil.sigam.bean.BeanCupo; 
import pe.edu.usil.sigam.bean.BeanPaciente; 
import pe.edu.usil.sigam.dao.CitaDAO; 
import pe.edu.usil.sigam.dao.CupoDAO; 
import pe.edu.usil.sigam.factoria.DAOFactory; 
import pe.edu.usil.sigam.util.NegocioException; 
import pe.edu.usil.sigam.util.Notificador; 

/** SS02 – Gestión de Citas: CUS05 Solicitar cita y CUS06 Reprogramar o cancelar cita. */ 
public class CitaService { 
    public static final BigDecimal TARIFA_SERVICIO = new BigDecimal("5.00"); 
    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 

    /** Agenda de los próximos 7 días con cupo disponible. */ 
    public List<BeanCupo> consultarAgenda(String dni) throws NegocioException { 
        obtenerPaciente(dni); 
        LocalDate hoy = LocalDate.now(); 
        return fabrica.getCupoDAO().listarCupos(hoy, hoy.plusDays(7)).stream() 
            .filter(c -> c.getCitasAsignadas() < c.getCuposProgramados()) 
            .collect(Collectors.toList()); 
    } 

    /** CUS05: ESC05-01 registra la cita; ESC05-02 informa si el cupo se agotó. */ 
    public int agregar(String dni, int idProgramacion) throws NegocioException { 
        BeanPaciente paciente = obtenerPaciente(dni); 
        if (!fabrica.getCupoDAO().verificarCupo(idProgramacion)) 
            throw new NegocioException("No hay cupos disponibles en el turno elegido. Elija otra fecha o turno."); 
        BeanCita cita = new BeanCita(); 
        cita.setIdPaciente(paciente.getIdPaciente()); 
        cita.setIdProgramacion(idProgramacion); 
        cita.setCosto("Vigente".equals(paciente.getCondicionSis()) ? BigDecimal.ZERO : TARIFA_SERVICIO); // RN07 
        int idCita = fabrica.getCitaDAO().agregar(cita); 
        enviarConfirmacion(paciente, "Cita registrada N.º " + idCita); 
        return idCita; 
    } 

    public List<BeanCita> buscarCitasVigentes(String dni) throws NegocioException { 
        BeanPaciente paciente = obtenerPaciente(dni); 
        return fabrica.getCitaDAO().buscarVigentesPorPaciente(paciente.getIdPaciente()); 
    } 

    /** CUS06 – ESC06-01: si no hay cupo en la nueva fecha, la cita original se mantiene. */ 
    public boolean reprogramar(String dni, int idCita, int nuevaProgramacion) throws NegocioException { 
        BeanPaciente paciente = obtenerPaciente(dni); 
        CitaDAO citaDAO = fabrica.getCitaDAO(); 
        CupoDAO cupoDAO = fabrica.getCupoDAO(); 
        BeanCita cita = validarCitaVigente(citaDAO.buscar(idCita), paciente); 
        if (!cupoDAO.verificarCupo(nuevaProgramacion)) 
            throw new NegocioException("No hay cupo en la nueva fecha. Se mantiene su cita original."); 
        boolean ok = citaDAO.actualizarProgramacion(cita.getIdCita(), nuevaProgramacion); // libera el cupo anterior 
        if (ok) enviarConfirmacion(paciente, "Su cita N.º " + idCita + " fue reprogramada."); 
        return ok; 
    } 

    /** CUS06 – ESC06-02: la cita pasa a Cancelada y el cupo queda libre (RN06). */ 
    public boolean cancelar(String dni, int idCita) throws NegocioException { 
        BeanPaciente paciente = obtenerPaciente(dni); 
        CitaDAO citaDAO = fabrica.getCitaDAO(); 
        validarCitaVigente(citaDAO.buscar(idCita), paciente); 
        boolean ok = citaDAO.cambiarEstado(idCita, "Cancelada"); 
        if (ok) enviarConfirmacion(paciente, "Su cita N.º " + idCita + " fue cancelada."); 
        return ok; 
    } 

    public void enviarConfirmacion(BeanPaciente paciente, String mensaje) { 
        Notificador.enviarCorreo(paciente.getCorreo(), "Centro de Salud La Molina", mensaje); 
    } 

    private BeanPaciente obtenerPaciente(String dni) throws NegocioException { 
        BeanPaciente p = fabrica.getPacienteDAO().buscarPorDNI(dni); 
        if (p == null) throw new NegocioException("Paciente no registrado. Acérquese a admisión."); 
        return p; 
    } 

    private BeanCita validarCitaVigente(BeanCita cita, BeanPaciente paciente) throws NegocioException { 
        if (cita == null || cita.getIdPaciente() != paciente.getIdPaciente() 
                || !"Programada".equals(cita.getEstado()) || cita.getFecha().isBefore(LocalDate.now())) 
            throw new NegocioException("La cita no está vigente."); 
        return cita; 
    } 
} 