package pe.edu.usil.sigam.servlet;
import java.io.IOException; 

import javax.servlet.ServletException; 

import javax.servlet.annotation.WebServlet; 

import javax.servlet.http.HttpServletRequest; 

import javax.servlet.http.HttpServletResponse; 

import pe.edu.usil.sigam.bean.BeanUsuario; 

import pe.edu.usil.sigam.service.UsuarioService; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** CUS13 Gestionar usuarios y roles. Vista: gestionarUsuario.jsp (Form_Usuario). */ 

@WebServlet("/usuario") 

public class UsuarioServlet extends BaseServlet { 

    private final UsuarioService service = new UsuarioService(); 

  

    @Override 

    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 

        if (!verificarRol(req, resp, "Administrador")) return; 

        req.setAttribute("roles", service.listarRoles()); 

        if ("registrar".equals(req.getParameter("accion"))) { 

            BeanUsuario u = new BeanUsuario(); 

            u.setCodigoUsuario(req.getParameter("codigoUsuario")); 

            u.setDni(req.getParameter("dni")); 

            u.setNombres(req.getParameter("nombres")); 

            u.setApellidos(req.getParameter("apellidos")); 

            u.setIdRol(entero(req, "idRol")); 

            try { 

                service.registrarUsuario(u, req.getParameter("clave")); 

                req.setAttribute("exito", "Usuario registrado."); 

            } catch (NegocioException e) { 

                req.setAttribute("error", e.getMessage()); 

            } 

        } 

        forward(req, resp, "gestionarUsuario.jsp"); 

    } 

} 