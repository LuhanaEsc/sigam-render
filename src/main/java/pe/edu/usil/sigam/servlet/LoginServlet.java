package pe.edu.usil.sigam.servlet;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import pe.edu.usil.sigam.bean.BeanUsuario;
import pe.edu.usil.sigam.service.UsuarioService;

/** CUS12 Iniciar sesión. Vista: login.jsp (Form_Login); destino: menu.jsp según el rol. */
@WebServlet("/login")
public class LoginServlet extends BaseServlet {
    private final UsuarioService service = new UsuarioService();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String codigo = req.getParameter("codigo");
        String clave = req.getParameter("clave");

        if (codigo == null || codigo.isBlank() || clave == null || clave.isBlank()) {
            req.setAttribute("error", "Debe ingresar su código de usuario y contraseña.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        try {
            BeanUsuario u = service.autenticar(codigo.trim(), clave, req.getRemoteAddr());
            HttpSession anterior = req.getSession(false);
            if (anterior != null) anterior.invalidate();
            HttpSession sesion = req.getSession(true);
            sesion.setMaxInactiveInterval(UsuarioService.MINUTOS_SESION * 60); // RNF12
            sesion.setAttribute("usuario", u);
            forward(req, resp, "menu.jsp");
        } catch (Exception e) {
            req.setAttribute("error", traducirError(e));
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}