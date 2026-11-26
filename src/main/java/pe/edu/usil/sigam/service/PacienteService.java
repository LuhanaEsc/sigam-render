package pe.edu.usil.sigam.service;
import pe.edu.usil.sigam.bean.BeanPaciente; 
import pe.edu.usil.sigam.dao.PacienteDAO; 
import pe.edu.usil.sigam.factoria.DAOFactory; 
import pe.edu.usil.sigam.util.NegocioException; 

/** SS01 – Admisión y Registro: CUS01, CUS02 y CUS03. */ 
public class PacienteService { 
    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 
    public BeanPaciente buscarPorDNI(String dni) throws NegocioException { 
        validarFormatoDni(dni); 
        return fabrica.getPacienteDAO().buscarPorDNI(dni); 
    } 

    /** CUS02: si RENIEC responde precarga los datos; si no, el registro será manual (ESC02-2). */ 
    public BeanPaciente validarIdentidad(String dni) throws NegocioException { 
        validarFormatoDni(dni); 
        BeanPaciente datos = fabrica.getReniecDAO().consultarIdentidad(dni); 
        if (datos == null) { 
            datos = new BeanPaciente(); 
            datos.setDni(dni); 
            datos.setEstadoValidacion("No validado"); 
        } 
        return datos; 
    } 

    /** CUS03: Vigente, No vigente o Pendiente si el SIS no responde (RN07). */ 
    public String verificarAfiliacion(String dni) { 
        return fabrica.getSisDAO().consultarAfiliacion(dni); 
    } 

    /** CUS01 – ESC01-01: registra al paciente nuevo y apertura su historia clínica. */ 
    public int agregar(BeanPaciente p) throws NegocioException { 
        validarFormatoDni(p.getDni()); 
        PacienteDAO dao = fabrica.getPacienteDAO(); 
        if (dao.buscarPorDNI(p.getDni()) != null) 
            throw new NegocioException("El paciente con DNI " + p.getDni() + " ya está registrado."); 
        if (p.getTelefono() == null || !p.getTelefono().matches("\\d{9}")) 
            throw new NegocioException("El teléfono debe tener 9 dígitos."); 
        if (p.getCondicionSis() == null) p.setCondicionSis(verificarAfiliacion(p.getDni())); 
        return dao.agregar(p); 
    } 

    /** CUS01 – ESC01-02: actualiza teléfono, correo y dirección. */ 
    public boolean actualizar(BeanPaciente p) throws NegocioException { 
        BeanPaciente actual = buscarPorDNI(p.getDni()); 
        if (actual == null) throw new NegocioException("Paciente no registrado."); 
        actual.setTelefono(p.getTelefono()); 
        actual.setCorreo(p.getCorreo()); 
        actual.setDireccion(p.getDireccion()); 
        return fabrica.getPacienteDAO().actualizar(actual); 
    } 

    private void validarFormatoDni(String dni) throws NegocioException { 
        if (dni == null || !dni.matches("\\d{8}")) 
            throw new NegocioException("El DNI debe tener 8 dígitos numéricos (RN01)."); 
    } 
} 