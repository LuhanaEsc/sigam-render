<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, pe.edu.usil.sigam.bean.BeanTriaje, pe.edu.usil.sigam.bean.BeanHistorialItem" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    BeanTriaje triaje = (BeanTriaje) request.getAttribute("triaje");
    List<BeanHistorialItem> historial = (List<BeanHistorialItem>) request.getAttribute("historial");
    Integer idAtencion = (Integer) request.getAttribute("idAtencion");
    String error = (String) request.getAttribute("error");
    String exito = (String) request.getAttribute("exito");
    String dni = request.getParameter("dni") != null ? request.getParameter("dni").trim() : "";
    String idOrden = request.getParameter("idOrdenAtencion") != null ? request.getParameter("idOrdenAtencion").trim() : "";
    boolean buscoDatos = "POST".equalsIgnoreCase(request.getMethod()) && (!dni.isEmpty() || !idOrden.isEmpty());
%>

<h4 class="fw-bold text-primary mb-3">Consulta de Medicina General (CUS08)</h4>

<% if (error != null && !error.isEmpty()) { %>
<div class="alert alert-danger alert-dismissible fade show" role="alert">
    <strong>Error:</strong> <%= error %>
    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Cerrar"></button>
</div>
<% } %>

<% if (exito != null && !exito.isEmpty()) { %>
<div class="alert alert-success alert-dismissible fade show" role="alert">
    <strong>¡Listo!</strong> <%= exito %>
    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Cerrar"></button>
</div>
<% } %>

<div class="card card-sigam mb-4">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/atencion" method="post" class="row g-3 align-items-end">
            <div class="col-md-4">
                <label class="form-label fw-semibold">DNI del Paciente *</label>
                <input type="text" name="dni" class="form-control" value="<%= dni %>" pattern="\d{8}" maxlength="8" required>
            </div>
            <div class="col-md-4">
                <label class="form-label fw-semibold">ID Orden de Atención *</label>
                <input type="number" name="idOrdenAtencion" class="form-control" value="<%= idOrden %>" min="1" required>
            </div>
            <div class="col-md-4">
                <button type="submit" class="btn btn-principal">Cargar Triaje e Historia</button>
            </div>
        </form>
    </div>
</div>

<% if (triaje != null) { %>
<div class="alert alert-info">
    <strong>Signos Vitales (Triaje):</strong>
    Temp: <%= triaje.getTemperatura() %> °C |
    PA: <%= triaje.getPresionArterial() %> mmHg |
    FC: <%= triaje.getFrecuenciaCardiaca() %> lpm |
    Peso: <%= triaje.getPeso() %> kg |
    Talla: <%= triaje.getTalla() %> m |
    <span class="badge bg-danger">Prioridad <%= triaje.getPrioridad() %></span>
    <div class="mt-1"><strong>Síntomas:</strong> <%= triaje.getSintomas() != null ? triaje.getSintomas() : "Ninguno" %></div>
</div>
<% } else if (buscoDatos && !idOrden.isEmpty()) { %>
<div class="alert alert-warning">
    No se encontró registro de triaje para la <strong>Orden de Atención #<%= idOrden %></strong>.
</div>
<% } %>

<div class="card card-sigam mb-4">
    <div class="card-header bg-white fw-bold">Registro de Atención Médica</div>
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/atencion" method="post">
            <input type="hidden" name="accion" value="registrar">
            <input type="hidden" name="dni" value="<%= dni %>">
            <input type="hidden" name="idOrdenAtencion" value="<%= idOrden %>">

            <div class="row g-3">
                <div class="col-md-8">
                    <label class="form-label fw-semibold">Motivo de Consulta *</label>
                    <input type="text" name="motivoConsulta" class="form-control" maxlength="255" required>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Código Diagnóstico CIE-10 *</label>
                    <input type="text" name="codigoCie10" class="form-control" placeholder="Ej. R51, J00, I10" required>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Tratamiento (Receta Médica) *</label>
                    <textarea name="tratamiento" class="form-control" rows="3" required></textarea>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Indicaciones y Recomendaciones</label>
                    <textarea name="indicaciones" class="form-control" rows="2"></textarea>
                </div>
            </div>

            <div class="d-flex justify-content-between align-items-center mt-4">
                <div>
                    <% if (idAtencion != null) { %>
                    <a href="<%= request.getContextPath() %>/referencia?idAtencion=<%= idAtencion %>"
                       class="btn btn-outline-danger">Emitir Referencia (Atención #<%= idAtencion %>)</a>
                    <% } %>
                </div>
                <div class="d-flex gap-2">
                    <a href="<%= request.getContextPath() %>/menu.jsp" class="btn btn-secondary">Cancelar</a>
                    <button type="submit" class="btn btn-principal">Guardar Atención</button>
                </div>
            </div>
        </form>
    </div>
</div>

<% if (historial != null && !historial.isEmpty()) { %>
<div class="card card-sigam">
    <div class="card-header bg-white fw-bold">Antecedentes en Historia Clínica</div>
    <div class="card-body p-0">
        <table class="table table-sm table-striped mb-0">
            <thead>
                <tr><th>Fecha</th><th>Tipo</th><th>Resumen</th><th>Detalle</th></tr>
            </thead>
            <tbody>
            <% for (BeanHistorialItem item : historial) { %>
                <tr>
                    <td><%= item.getFecha() != null ? item.getFecha().toLocalDate() : "" %></td>
                    <td><span class="badge bg-secondary"><%= item.getTipo() %></span></td>
                    <td><%= item.getResumen() %></td>
                    <td><%= item.getDetalle() %></td>
                </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>
<% } else if (buscoDatos && !dni.isEmpty() && error == null) { %>
<div class="alert alert-secondary">
    El paciente con DNI <strong><%= dni %></strong> no registra antecedentes previos en su historia clínica.
</div>
<% } %>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>