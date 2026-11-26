package pe.edu.usil.sigam.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.edu.usil.sigam.bean.BeanCupo;
import pe.edu.usil.sigam.service.CupoService;
import pe.edu.usil.sigam.util.NegocioException;

/** CUS04 Programar cupos. Vista: programarCupos.jsp (Form_Cupo). */
@WebServlet("/cupo")
public class CupoServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final CupoService service = new CupoService();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        if (!verificarRol(req, resp, "Administrador")) {
            return;
        }

        try {
            String accion = req.getParameter("accion");
            if ("registrar".equals(accion)) {
                BeanCupo c = new BeanCupo();
                c.setIdConsultorio(entero(req, "idConsultorio"));
                c.setIdMedico(entero(req, "idMedico"));
                c.setFecha(fecha(req, "fecha"));
                c.setTurno(req.getParameter("turno"));
                c.setCuposProgramados(entero(req, "cuposProgramados"));
                service.agregar(c);
                req.setAttribute("exito", "Programación registrada.");
            } else if ("actualizar".equals(accion)) {
                service.actualizar(entero(req, "idProgramacion"), entero(req, "cuposProgramados"));
                req.setAttribute("exito", "Programación actualizada.");
            }
        } catch (NegocioException e) {
            req.setAttribute("error", e.getMessage());
        } catch (Exception e) {
            req.setAttribute("error", traducirError(e));
        }

        forward(req, resp, "programarCupos.jsp");
    }
}