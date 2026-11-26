package pe.edu.usil.sigam.servlet;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import pe.edu.usil.sigam.bean.BeanUsuario;
import pe.edu.usil.sigam.util.NegocioException;

public abstract class BaseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        super.service(req, resp);
    }

    /** RN12: solo entra quien tenga sesión y uno de los roles permitidos. */
    protected boolean verificarRol(HttpServletRequest req, HttpServletResponse resp,
                                   String... rolesPermitidos) throws ServletException, IOException {
        BeanUsuario u = usuarioEnSesion(req);
        if (u == null) {
            req.setAttribute("error", "Su sesión expiró. Inicie sesión nuevamente.");
            forward(req, resp, "login.jsp");
            return false;
        }
        for (String rol : rolesPermitidos) {
            if (rol.equalsIgnoreCase(u.getNombreRol())) {
                return true;
            }
        }
        resp.sendError(HttpServletResponse.SC_FORBIDDEN, "No tiene permiso para esta operación.");
        return false;
    }

    /** Usuario autenticado guardado en la sesión, o null si no hay sesión. */
    protected BeanUsuario usuarioEnSesion(HttpServletRequest req) {
        HttpSession sesion = req.getSession(false);
        return (sesion == null) ? null : (BeanUsuario) sesion.getAttribute("usuario");
    }

    protected void forward(HttpServletRequest req, HttpServletResponse resp, String jsp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/" + jsp).forward(req, resp);
    }

    /** Lee un parámetro entero. Vacío = 0; si no es número, lanza NegocioException. */
    protected int entero(HttpServletRequest req, String nombre) {
        String valor = req.getParameter(nombre);
        if (valor == null || valor.isBlank()) {
            return 0;
        }
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            throw new NegocioException("El campo '" + nombre + "' debe ser un número entero.");
        }
    }

    /** Lee un parámetro fecha (yyyy-MM-dd). Vacío = null; si es inválida, lanza NegocioException. */
    protected LocalDate fecha(HttpServletRequest req, String nombre) {
        String valor = req.getParameter(nombre);
        if (valor == null || valor.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(valor.trim());
        } catch (DateTimeParseException e) {
            throw new NegocioException("El campo '" + nombre + "' no tiene una fecha válida.");
        }
    }

    protected String traducirError(Exception e) {
        if (e instanceof NegocioException) {
            return e.getMessage();
        }
        Throwable causa = (e.getCause() != null) ? e.getCause() : e;
        String msg = (causa.getMessage() != null) ? causa.getMessage().toLowerCase() : "";

        if (msg.contains("autentificaci") || msg.contains("password")) {
            return "Error de conexión con la base de datos: credenciales incorrectas.";
        }
        if (msg.contains("connection refused") || msg.contains("no se pudo establecer")) {
            return "No hay conexión con el servidor de base de datos.";
        }
        if (msg.contains("duplicate key") || msg.contains("llave duplicada") || msg.contains("unique")) {
            return "Ya existe un registro con esos mismos datos en el sistema.";
        }
        if (msg.contains("foreign key") || msg.contains("llave foránea") || msg.contains("fkey")) {
            if (msg.contains("id_medico") || msg.contains("medico")) {
                return "El médico asignado no existe o el ID ingresado no es válido.";
            }
            return "El registro seleccionado no existe o está asociado a otros datos.";
        }
        return "No se pudo completar la operación. Verifique los datos ingresados.";
    }
}