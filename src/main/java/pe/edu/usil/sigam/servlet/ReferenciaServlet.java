package pe.edu.usil.sigam.servlet;
import java.io.IOException; 
import javax.servlet.ServletException; 
import javax.servlet.annotation.WebServlet; 
import javax.servlet.http.HttpServletRequest; 
import javax.servlet.http.HttpServletResponse; 
import pe.edu.usil.sigam.bean.BeanReferencia; 
import pe.edu.usil.sigam.service.ReferenciaService; 
import pe.edu.usil.sigam.util.NegocioException; 

/** CUS10 Emitir referencia. Vista: emitirReferencia.jsp (Form_Referencia). */ 
@WebServlet("/referencia") 
public class ReferenciaServlet extends BaseServlet { 
    private final ReferenciaService service = new ReferenciaService(); 

    @Override 
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 
        if (!verificarRol(req, resp, "Médico")) return; 
        req.setAttribute("establecimientos", service.listarEstablecimientos()); 
        if ("emitir".equals(req.getParameter("accion"))) { 
            try { 
                BeanReferencia r = service.emitir(entero(req, "idAtencion"), 
                        entero(req, "idEstablecimiento"), req.getParameter("motivo")); 
                req.setAttribute("referencia", r); 
                req.setAttribute("exito", "Referencia emitida. Puede descargar o imprimir el PDF."); 
            } catch (NegocioException e) { 
                req.setAttribute("error", e.getMessage()); 
            } 
        } 
        forward(req, resp, "emitirReferencia.jsp"); 
    } 
} 