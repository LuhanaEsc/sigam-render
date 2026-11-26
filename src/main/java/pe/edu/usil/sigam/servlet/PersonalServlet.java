package pe.edu.usil.sigam.servlet;

import java.io.IOException; 

import javax.servlet.ServletException; 

import javax.servlet.annotation.WebServlet; 

import javax.servlet.http.HttpServletRequest; 

import javax.servlet.http.HttpServletResponse; 

import pe.edu.usil.sigam.bean.BeanPersonal; 

import pe.edu.usil.sigam.service.PersonalService; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** CUS14 Gestionar personal asistencial y administrativo. Vista: gestionarPersonal.jsp (Form_Personal). */ 

@WebServlet("/personal") 

public class PersonalServlet extends BaseServlet { 

    private final PersonalService service = new PersonalService(); 

  

    @Override 

    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 

        if (!verificarRol(req, resp, "Administrador")) return; 

        if ("registrar".equals(req.getParameter("accion"))) { 

            BeanPersonal p = new BeanPersonal(); 

            p.setTipoPersonal(req.getParameter("tipoPersonal")); 

            p.setNumeroColegiatura(req.getParameter("numeroColegiatura")); 

            p.setTurno(req.getParameter("turno")); 

            p.setCargo(req.getParameter("cargo")); 

            try { 

                service.registrarPerfil(req.getParameter("codigoUsuario"), p); 

                req.setAttribute("exito", "Perfil registrado."); 

            } catch (NegocioException e) { 

                req.setAttribute("error", e.getMessage()); 

            } 

        } 

        forward(req, resp, "gestionarPersonal.jsp"); 

    } 

} 