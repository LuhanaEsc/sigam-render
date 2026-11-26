package pe.edu.usil.sigam.servlet;
import java.io.IOException; 
import javax.servlet.ServletException; 
import javax.servlet.annotation.WebServlet; 
import javax.servlet.http.HttpServletRequest; 
import javax.servlet.http.HttpServletResponse; 
import pe.edu.usil.sigam.service.AsistenciaService; 
import pe.edu.usil.sigam.util.NegocioException; 

/** CUS15 Confirmar asistencia. Vista: confirmarAsistencia.jsp (Form_Asistencia). */ 
@WebServlet("/asistencia") 
public class AsistenciaServlet extends BaseServlet { 
    private final AsistenciaService service = new AsistenciaService(); 

    @Override 
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 
        if (!verificarRol(req, resp, "Personal de admisión")) return; 
        String dni = req.getParameter("dni"); 
        try { 
            if ("buscar".equals(req.getParameter("accion"))) { 
                req.setAttribute("cita", service.buscarCitaDelDia(dni)); 
            } else if ("confirmar".equals(req.getParameter("accion"))) { 
                req.setAttribute("orden", service.confirmarAsistencia(dni));   // muestra el ticket 
            } 
        } catch (NegocioException e) { 
            req.setAttribute("error", e.getMessage()); 
        } 
        forward(req, resp, "confirmarAsistencia.jsp"); 
    }
} 