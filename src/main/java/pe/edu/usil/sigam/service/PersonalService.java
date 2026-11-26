package pe.edu.usil.sigam.service;

import java.util.Map; 

import pe.edu.usil.sigam.bean.BeanPersonal; 

import pe.edu.usil.sigam.bean.BeanUsuario; 

import pe.edu.usil.sigam.dao.PersonalDAO; 

import pe.edu.usil.sigam.factoria.DAOFactory; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** SS07 – Seguridad: CUS14 Gestionar personal asistencial y administrativo. */ 

public class PersonalService { 

    /** Tipo de personal → código de rol que le corresponde. */ 

    private static final Map<String, String> ROL_POR_TIPO = Map.of( 

        "Medico", "MED", "Enfermero", "ENF", "PersonalAdmision", "ADM", "Administrador", "ADMIN"); 

    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 

  

    public boolean registrarPerfil(String codigoUsuario, BeanPersonal perfil) throws NegocioException { 

        BeanUsuario u = fabrica.getUsuarioDAO().buscarPorCodigo(codigoUsuario); 

        if (u == null) throw new NegocioException("El código no corresponde a ningún usuario.");       // ESC14-02 

        PersonalDAO dao = fabrica.getPersonalDAO(); 

        if (dao.verificarPerfilRegistrado(u.getIdUsuario())) 

            throw new NegocioException("El usuario ya tiene un perfil registrado.");                // ESC14-03 

        String rolEsperado = ROL_POR_TIPO.get(perfil.getTipoPersonal()); 

        String rolUsuario = fabrica.getRolDAO().buscar(u.getIdRol()).getCodigoRol(); 

        if (!rolUsuario.equals(rolEsperado)) 

            throw new NegocioException("El rol del usuario no corresponde al tipo de personal."); // ESC14-04 

        perfil.setIdUsuario(u.getIdUsuario()); 

        return dao.agregar(perfil);                                                                 // ESC14-01 

    } 

} 