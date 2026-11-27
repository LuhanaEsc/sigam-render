package pe.edu.usil.sigam.servlet;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.edu.usil.sigam.bean.BeanAtencion;
import pe.edu.usil.sigam.bean.BeanHistorialItem;
import pe.edu.usil.sigam.bean.BeanPaciente;
import pe.edu.usil.sigam.bean.BeanTriaje;
import pe.edu.usil.sigam.dao.postgresql.PostgreSqlPacienteDAO;
import pe.edu.usil.sigam.service.AtencionService;
import pe.edu.usil.sigam.util.NegocioException;

@WebServlet("/AtencionServlet")
public class AtencionServlet extends BaseServlet {

    private final AtencionService atencionService = new AtencionService();
    private final PostgreSqlPacienteDAO pacienteDAO = new PostgreSqlPacienteDAO();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!verificarRol(req, resp, "Médico", "Médico general", "Administrador")) return;

        req.setCharacterEncoding("UTF-8");
        String accion = req.getParameter("accion");

        try {
            if ("guardar".equals(accion)) {
                guardarAtencion(req);
            } else if ("cargar".equals(accion) || req.getParameter("idOrdenAtencion") != null) {
                cargarDatosPorOrden(req);
            }
        } catch (Exception e) {
            req.setAttribute("error", traducirError(e));
        }

        forward(req, resp, "AtencionMedica.jsp");
    }

    private void cargarDatosPorOrden(HttpServletRequest req) throws Exception {
        String idOrdenStr = req.getParameter("idOrdenAtencion");
        req.setAttribute("idOrdenBuscada", idOrdenStr);

        if (idOrdenStr == null || idOrdenStr.trim().isEmpty()) {
            throw new NegocioException("Ingrese un ID de Orden de Atención válido.");
        }

        int idOrdenAtencion;
        try {
            idOrdenAtencion = Integer.parseInt(idOrdenStr.trim());
            if (idOrdenAtencion <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            throw new NegocioException("El ID de Orden de Atención debe ser un número entero positivo.");
        }

        BeanPaciente paciente = pacienteDAO.buscarPorOrdenAtencion(idOrdenAtencion);
        if (paciente == null) {
            throw new NegocioException("No se encontró ninguna Orden de Atención con el ID #" + idOrdenAtencion + ".");
        }

        req.setAttribute("paciente", paciente);

        BeanTriaje triaje = atencionService.obtenerTriaje(idOrdenAtencion);
        req.setAttribute("triaje", triaje);
        if (triaje == null) {
            req.setAttribute("avisoTriaje", "No se encontró registro de triaje para la Orden de Atención #" + idOrdenAtencion + ".");
        }

        List<BeanHistorialItem> historia = atencionService.consultarHistoria(paciente.getDni());
        req.setAttribute("historiaClinica", historia != null ? historia : Collections.emptyList());
    }

    private void guardarAtencion(HttpServletRequest req) throws Exception {
        String idOrdenStr = req.getParameter("idOrdenAtencion");
        String dni = req.getParameter("dni");
        String motivoConsulta = req.getParameter("motivoConsulta");
        String cie10 = req.getParameter("cie10");
        String tratamiento = req.getParameter("tratamiento");

        int idOrdenAtencion = Integer.parseInt(idOrdenStr.trim());

        BeanAtencion atencion = new BeanAtencion();
        atencion.setIdOrdenAtencion(idOrdenAtencion);
        atencion.setMotivoConsulta(motivoConsulta);
        atencion.setTratamiento(tratamiento);

        int idRegistrado = atencionService.registrar(dni, atencion, cie10);
        req.setAttribute("exito", "Atención médica #" + idRegistrado + " registrada correctamente para el DNI " + dni + ".");
        cargarDatosPorOrden(req);
    }
}