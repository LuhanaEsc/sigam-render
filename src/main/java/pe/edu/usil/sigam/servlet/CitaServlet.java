package pe.edu.usil.sigam.servlet;
import java.io.IOException; 
import javax.servlet.ServletException; 
import javax.servlet.annotation.WebServlet; 
import javax.servlet.http.HttpServletRequest; 
import javax.servlet.http.HttpServletResponse; 
import pe.edu.usil.sigam.service.CitaService; 
import pe.edu.usil.sigam.util.NegocioException; 

/** CUS05 Solicitar cita (solicitarCita.jsp) y CUS06 Reprogramar o cancelar cita (gestionarCita.jsp). */ 
@WebServlet("/cita") 
public class CitaServlet extends BaseServlet { 
    private final CitaService service = new CitaService(); 

    @Override 
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 
        String accion = req.getParameter("accion"); 
        String dni = req.getParameter("dni"); 
        String vista = "solicitarCita.jsp"; 
        try { 
            switch (accion == null ? "" : accion) { 
                case "consultarAgenda": 
                    req.setAttribute("agenda", service.consultarAgenda(dni)); 
                    break; 
                case "confirmar": 
                    int id = service.agregar(dni, entero(req, "idProgramacion")); 
                    req.setAttribute("exito", "Cita N.º " + id + " registrada. Se envió la confirmación."); 
                    break; 
                case "listarVigentes": 
                    vista = "gestionarCita.jsp"; 
                    req.setAttribute("citas", service.buscarCitasVigentes(dni)); 
                    break; 
                case "reprogramar": 
                    vista = "gestionarCita.jsp"; 
                    service.reprogramar(dni, entero(req, "idCita"), entero(req, "idProgramacion")); 
                    req.setAttribute("exito", "Cita reprogramada."); 
                    break; 
                case "cancelar": 
                    vista = "gestionarCita.jsp"; 
                    service.cancelar(dni, entero(req, "idCita")); 
                    req.setAttribute("exito", "Cita cancelada. El cupo quedó libre."); 
                    break; 
                default: 
                    break; 
            } 
        } catch (NegocioException e) { 
            req.setAttribute("error", e.getMessage()); 
        } 
        forward(req, resp, vista); 
    } 
} 