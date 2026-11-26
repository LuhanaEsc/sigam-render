package pe.edu.usil.sigam.servlet;

import java.io.IOException; 

import javax.servlet.ServletException; 

import javax.servlet.annotation.WebServlet; 

import javax.servlet.http.HttpServletRequest; 

import javax.servlet.http.HttpServletResponse; 

import pe.edu.usil.sigam.bean.BeanReporte; 

import pe.edu.usil.sigam.service.ReporteService; 

import pe.edu.usil.sigam.util.NegocioException; 

  

/** CUS11 Generar reportes. Vista: generarReporte.jsp (Form_Reporte). */ 

@WebServlet("/reporte") 

public class ReporteServlet extends BaseServlet { 

    private final ReporteService service = new ReporteService(); 

  

    @Override 

    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 

        if (!verificarRol(req, resp, "Administrador")) return; 

        try { 

            BeanReporte r = service.generarReporte(fecha(req, "desde"), fecha(req, "hasta")); 

            if ("exportar".equals(req.getParameter("accion"))) { 

                byte[] pdf = service.exportarPDF(r); 

                resp.setContentType("application/pdf"); 

                resp.setHeader("Content-Disposition", "attachment; filename=reporte_gestion.pdf"); 

                resp.getOutputStream().write(pdf); 

                return; 

            } 

            req.setAttribute("reporte", r); 

        } catch (NegocioException e) { 

            req.setAttribute("error", e.getMessage()); 

        } 

        forward(req, resp, "generarReporte.jsp"); 

    } 

} 