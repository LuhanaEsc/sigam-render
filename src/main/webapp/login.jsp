<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    if ("1".equals(request.getParameter("logout"))) {
        session.invalidate();
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Iniciar Sesión - SIGAM</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/css/sigam.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container d-flex justify-content-center align-items-center flex-grow-1 py-5">
    <div class="card card-sigam shadow-sm" style="max-width: 420px; width: 100%;">
        <div class="card-body p-4">
            <div class="text-center mb-4">
                <span class="badge bg-danger mb-2 px-3 py-2">MINSA - DIRIS LIMA ESTE</span>
                <h4 class="fw-bold text-primary mb-1">Centro de Salud La Molina</h4>
                <p class="text-muted mb-0">Sistema de Gestión de Atención Médica (SIGAM)</p>
            </div>

            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-danger py-2"><%= request.getAttribute("error") %></div>
            <% } %>

            <form action="<%= request.getContextPath() %>/login" method="post">
                <div class="mb-3">
                    <label for="codigo" class="form-label fw-semibold">Código de usuario</label>
                    <input type="text" class="form-control" id="codigo" name="codigo"
                           placeholder="Ej. ADM001 / MED001" required autofocus>
                </div>
                <div class="mb-4">
                    <label for="clave" class="form-label fw-semibold">Contraseña</label>
                    <input type="password" class="form-control" id="clave" name="clave"
                           placeholder="Ingrese su contraseña" required>
                </div>
                <div class="d-grid gap-2">
                    <button type="submit" class="btn btn-principal fw-semibold">Iniciar sesión</button>
                    <a href="<%= request.getContextPath() %>/solicitarCita.jsp"
                       class="btn btn-outline-secondary btn-sm mt-2">
                        Portal del Paciente: Reservar cita sin iniciar sesión
                    </a>
                </div>
            </form>
        </div>
    </div>
</div>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>