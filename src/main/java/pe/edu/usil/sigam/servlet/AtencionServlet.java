package pe.edu.usil.sigam.servlet;
import java.io.IOException; 
import javax.servlet.ServletException; 
import javax.servlet.annotation.WebServlet; 
import javax.servlet.http.HttpServletRequest; 
import javax.servlet.http.HttpServletResponse; 
import pe.edu.usil.sigam.bean.BeanAtencion; 
import pe.edu.usil.sigam.service.AtencionService; 
import pe.edu.usil.sigam.util.NegocioException; 

/** CUS08 Registrar atención médica. Vista: AtencionMedica.jsp (Form_Atencion). */ 
@WebServlet("/atencion") 
public class AtencionServlet extends BaseServlet { 
    private final AtencionService service = new AtencionService(); 

    @Override 
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 
        if (!verificarRol(req, resp, "Médico")) return; 
        int idOrden = entero(req, "idOrdenAtencion"); 
        String dni = req.getParameter("dni"); 
        req.setAttribute("triaje", service.obtenerTriaje(idOrden)); 
        try { 
            req.setAttribute("historial", service.consultarHistoria(dni)); 
            if ("registrar".equals(req.getParameter("accion"))) { 
                BeanAtencion a = new BeanAtencion(); 
                a.setIdOrdenAtencion(idOrden); 
                a.setIdMedico(usuarioEnSesion(req).getIdUsuario()); 
                a.setMotivoConsulta(req.getParameter("motivoConsulta")); 
                a.setTratamiento(req.getParameter("tratamiento")); 
                a.setIndicaciones(req.getParameter("indicaciones")); 
                int id = service.registrar(dni, a, req.getParameter("codigoCie10")); 
                req.setAttribute("idAtencion", id); 
                req.setAttribute("exito", "Atención registrada. La cita quedó como Atendida."); 
            } 
        } catch (NegocioException e) { 
            req.setAttribute("error", e.getMessage()); 
        } 
        forward(req, resp, "AtencionMedica.jsp"); 
    } 
} 