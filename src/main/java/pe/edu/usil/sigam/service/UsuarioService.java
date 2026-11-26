package pe.edu.usil.sigam.service;
import java.util.List; 
import java.util.UUID; 
import pe.edu.usil.sigam.bean.BeanRol; 
import pe.edu.usil.sigam.bean.BeanUsuario; 
import pe.edu.usil.sigam.dao.UsuarioDAO; 
import pe.edu.usil.sigam.factoria.DAOFactory; 
import pe.edu.usil.sigam.util.HashUtil; 
import pe.edu.usil.sigam.util.NegocioException; 
  
/** SS07 – Seguridad: CUS12 Iniciar sesión y CUS13 Gestionar usuarios y roles. */ 

public class UsuarioService { 
    public static final int MINUTOS_SESION = 30; 
    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 

    /** CUS12: ESC12-01 devuelve el usuario con su rol; ESC12-02 deniega el acceso. */ 
    public BeanUsuario autenticar(String codigo, String clave, String ip) throws NegocioException { 
        UsuarioDAO dao = fabrica.getUsuarioDAO(); 
        BeanUsuario u = dao.buscarPorCodigo(codigo); 
        if (u == null || !HashUtil.verificar(clave, u.getClave())) 
            throw new NegocioException("Código o clave incorrectos."); 
        if (!"Activo".equals(u.getEstado())) 
            throw new NegocioException("El usuario está inactivo. Comuníquese con el administrador."); 
        dao.registrarSesion(u.getIdUsuario(), UUID.randomUUID().toString(), ip, MINUTOS_SESION); 
        u.setClave(null);   // la clave nunca sale de la capa de negocio 
        return u; 
    } 

    public List<BeanRol> listarRoles() { 
        return fabrica.getRolDAO().listar(); 
    } 

    /** CUS13: ESC13-01 registra; ESC13-02 rechaza un código repetido. */ 
    public int registrarUsuario(BeanUsuario u, String claveInicial) throws NegocioException { 
        UsuarioDAO dao = fabrica.getUsuarioDAO(); 
        if (!dao.verificarCodigoUnico(u.getCodigoUsuario())) 
            throw new NegocioException("El código de usuario " + u.getCodigoUsuario() + " ya está registrado."); 
        if (u.getDni() == null || !u.getDni().matches("\\d{8}")) 
            throw new NegocioException("El DNI debe tener 8 dígitos."); 
        if (fabrica.getRolDAO().buscar(u.getIdRol()) == null) 
            throw new NegocioException("Seleccione un rol válido."); 
        if (claveInicial == null || claveInicial.length() < 8) 
            throw new NegocioException("La clave debe tener al menos 8 caracteres."); 
        u.setClave(HashUtil.cifrar(claveInicial)); 
        return dao.agregar(u); 
    }   
} 