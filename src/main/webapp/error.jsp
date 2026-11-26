<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%
    Integer codigo = (Integer) request.getAttribute("javax.servlet.error.status_code");
    Throwable ex = (Throwable) request.getAttribute("javax.servlet.error.exception");
    String mensaje = "Ocurrió un problema al procesar la solicitud.";

    if (codigo != null && codigo == 404) {
        mensaje = "La página o recurso solicitado no existe.";
    } else if (ex != null) {
        Throwable causa = (ex.getCause() != null) ? ex.getCause() : ex;
        String texto = (causa.getMessage() != null) ? causa.getMessage().toLowerCase() : "";
        if (texto.contains("autentificaci") || texto.contains("password") || texto.contains("connection refused")) {
            mensaje = "No se pudo conectar con la base de datos del sistema. Verifique el servicio de PostgreSQL y sus credenciales.";
        } else if (causa.getMessage() != null && !causa.getMessage().isBlank()) {
            mensaje = causa.getMessage();
        }
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Aviso del Sistema - SIGAM</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/css/sigam.css" rel="stylesheet">
</head>
<body class="bg-light d-flex align-items-center justify-content-center" style="min-height: 100vh;">
    <div class="card card-sigam shadow-sm" style="max-width: 480px; width: 100%;">
        <div class="card-body p-4 text-center">
            <span class="badge bg-danger mb-2">SIGAM — Aviso</span>
            <h5 class="fw-bold text-primary mb-3">No se pudo completar la operación</h5>
            <div class="alert alert-danger text-start"><%= mensaje %></div>
            <a href="javascript:history.back()" class="btn btn-outline-secondary btn-sm me-2">Volver</a>
            <a href="<%= request.getContextPath() %>/login.jsp" class="btn btn-principal btn-sm">Ir al Inicio</a>
        </div>
    </div>
</body>
</html>