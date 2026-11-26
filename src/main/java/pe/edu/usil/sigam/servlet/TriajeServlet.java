package pe.edu.usil.sigam.servlet;
import java.io.IOException; 
import java.math.BigDecimal; 
import javax.servlet.ServletException; 
import javax.servlet.annotation.WebServlet; 
import javax.servlet.http.HttpServletRequest; 
import javax.servlet.http.HttpServletResponse; 
import pe.edu.usil.sigam.bean.BeanTriaje; 
import pe.edu.usil.sigam.service.TriajeService; 
import pe.edu.usil.sigam.util.NegocioException; 

/** CUS07 Registrar triaje. Vista: registrarTriaje.jsp (Form_Triaje). */ 
@WebServlet("/triaje") 
public class TriajeServlet extends BaseServlet { 
    private final TriajeService service = new TriajeService(); 

    @Override 
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { 
        if (!verificarRol(req, resp, "Enfermero")) return; 
        if ("registrar".equals(req.getParameter("accion"))) { 
            BeanTriaje t = new BeanTriaje(); 
            t.setIdOrdenAtencion(entero(req, "idOrdenAtencion")); 
            t.setIdEnfermero(usuarioEnSesion(req).getIdUsuario()); 
            t.setTemperatura(new BigDecimal(req.getParameter("temperatura"))); 
            t.setPresionArterial(req.getParameter("presionArterial")); 
            t.setFrecuenciaCardiaca(entero(req, "frecuenciaCardiaca")); 
            t.setPeso(new BigDecimal(req.getParameter("peso"))); 
            t.setTalla(new BigDecimal(req.getParameter("talla"))); 
            t.setSintomas(req.getParameter("sintomas")); 
            t.setPrioridad(req.getParameter("prioridad")); 

            try { 
                service.registrar(t, "si".equals(req.getParameter("confirmarValores"))); 
                req.setAttribute("imc", service.calcularIMC(t.getPeso(), t.getTalla())); 
                req.setAttribute("exito", "Triaje registrado con prioridad " + t.getPrioridad() + "."); 
            } catch (NegocioException e) { 
                req.setAttribute("camposFueraDeRango", service.validarRangos(t));   // se marcan en rojo 
                req.setAttribute("error", e.getMessage()); 
            } 
        } 
        req.setAttribute("cola", service.listarCola()); 
        forward(req, resp, "registrarTriaje.jsp"); 
    } 
} 