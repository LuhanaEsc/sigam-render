package pe.edu.usil.sigam.servlet;

import java.io.IOException;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.edu.usil.sigam.bean.BeanPaciente;
import pe.edu.usil.sigam.service.PacienteService;
import pe.edu.usil.sigam.util.NegocioException;

/** CUS01, CUS02 y CUS03. Vista: registrarPaciente.jsp (Form_Paciente). */
@WebServlet("/paciente")
public class PacienteServlet extends BaseServlet {
    private final PacienteService service = new PacienteService();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!verificarRol(req, resp, "Personal de admisión", "Administrador")) return;

        String accion = req.getParameter("accion");
        String dni = req.getParameter("dni");
        String dniLimpio = dni == null ? "" : dni.trim();

        try {
            switch (accion == null ? "" : accion) {
                case "validarIdentidad": // CUS02 y CUS03
                    validarFormatoDni(dniLimpio);
                    BeanPaciente validado = service.validarIdentidad(dniLimpio);
                    req.setAttribute("paciente", validado);
                    req.setAttribute("condicionSis", service.verificarAfiliacion(dniLimpio));
                    req.setAttribute("exito", "Identidad y afiliación SIS consultadas.");
                    break;

                case "buscar": // ESC01-02
                    validarFormatoDni(dniLimpio);
                    try {
                        BeanPaciente encontrado = service.buscarPorDNI(dniLimpio);
                        if (encontrado == null || encontrado.getIdPaciente() <= 0) {
                            req.setAttribute("aviso", "No encontrado, proceda a registrar.");
                            req.setAttribute("dniBuscado", dniLimpio);
                        } else {
                            req.setAttribute("paciente", encontrado);
                            req.setAttribute("exito", "Paciente encontrado. Puede actualizar sus datos.");
                        }
                    } catch (NegocioException e) {
                        String msg = e.getMessage() == null ? "" : e.getMessage().toLowerCase();
                        if (msg.contains("no encontrad")
                                || msg.contains("no existe")
                                || msg.contains("no registrado")
                                || msg.contains("no hay")) {
                            req.setAttribute("aviso", "No encontrado, proceda a registrar.");
                            req.setAttribute("dniBuscado", dniLimpio);
                        } else {
                            throw e;
                        }
                    }
                    break;

                case "registrar": // ESC01-01
                    service.agregar(leerFormulario(req));
                    req.setAttribute("exito", "Paciente registrado y historia clínica aperturada.");
                    break;

                case "actualizar": // ESC01-02
                    service.actualizar(leerFormulario(req));
                    req.setAttribute("exito", "Datos actualizados.");
                    break;

                default:
                    break;
            }
        } catch (Exception e) {
            req.setAttribute("error", traducirError(e));
        }

        forward(req, resp, "registrarPaciente.jsp");
    }

    private void validarFormatoDni(String dni) throws NegocioException {
        if (!dni.matches("\\d{8}")) {
            throw new NegocioException("El DNI debe tener exactamente 8 dígitos numéricos.");
        }
    }

    private BeanPaciente leerFormulario(HttpServletRequest req) {
        BeanPaciente p = new BeanPaciente();
        String dniForm = req.getParameter("dni");
        p.setDni(dniForm == null ? null : dniForm.trim());
        p.setNombres(req.getParameter("nombres"));
        p.setApellidos(req.getParameter("apellidos"));
        String fn = req.getParameter("fechaNacimiento");
        p.setFechaNacimiento(fn == null || fn.isBlank() ? null : LocalDate.parse(fn));
        p.setSexo(req.getParameter("sexo"));
        p.setTelefono(req.getParameter("telefono"));
        p.setCorreo(req.getParameter("correo"));
        p.setDireccion(req.getParameter("direccion"));
        p.setCondicionSis(req.getParameter("condicionSis"));
        p.setEstadoValidacion(req.getParameter("estadoValidacion"));
        return p;
    }
}