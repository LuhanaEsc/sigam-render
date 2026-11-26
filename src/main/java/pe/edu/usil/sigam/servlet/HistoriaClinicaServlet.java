package pe.edu.usil.sigam.servlet;

import java.io.IOException; 

import javax.servlet.ServletException; 

import javax.servlet.annotation.WebServlet; 

import javax.servlet.http.HttpServletRequest; 

import javax.servlet.http.HttpServletResponse; 

import pe.edu.usil.sigam.service.AtencionService; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** CUS09 Consultar historia clínica. Solo el rol Médico accede (RN12). Vista: historiaClinica.jsp. */ 

@WebServlet("/historia") 

public class HistoriaClinicaServlet extends BaseServlet { 

    private final AtencionService service = new AtencionService(); 

  

    @Override 

    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 

        if (!verificarRol(req, resp, "Médico")) return; 

        try { 

            req.setAttribute("historial", service.consultarHistoria(req.getParameter("dni"))); 

        } catch (NegocioException e) { 

            req.setAttribute("error", e.getMessage()); 

        } 

        forward(req, resp, "historiaClinica.jsp"); 

    } 

} 