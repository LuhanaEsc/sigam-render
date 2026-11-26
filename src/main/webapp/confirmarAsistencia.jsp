<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="pe.edu.usil.sigam.bean.BeanCita, pe.edu.usil.sigam.bean.BeanOrdenAtencion" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    BeanCita cita = (BeanCita) request.getAttribute("cita");
    BeanOrdenAtencion orden = (BeanOrdenAtencion) request.getAttribute("orden");
    String dni = request.getParameter("dni") != null ? request.getParameter("dni") : "";
%>

<h4 class="fw-bold text-primary mb-3">Confirmar Asistencia y Generar Ticket (CUS15)</h4>

<div class="card card-sigam mb-4">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/asistencia" method="post" class="row g-3 align-items-end">
            <input type="hidden" name="accion" value="buscar">
            <div class="col-md-4">
                <label class="form-label fw-semibold">DNI del Paciente *</label>
                <input type="text" name="dni" class="form-control" value="<%= dni %>" pattern="\d{8}" maxlength="8" required>
            </div>
            <div class="col-md-8">
                <button type="submit" class="btn btn-principal">Buscar Cita del Día</button>
            </div>
        </form>
    </div>
</div>

<% if (cita != null) { %>
<div class="card card-sigam mb-4">
    <div class="card-header bg-white fw-bold">Cita Vigente Encontrada</div>
    <div class="card-body">
        <p class="mb-2"><strong>N.º Cita:</strong> #<%= cita.getIdCita() %> | <strong>Fecha:</strong> <%= cita.getFecha() %> | <strong>Turno:</strong> <%= cita.getTurno() %></p>
        <p class="mb-3"><strong>Costo a pagar en caja:</strong> S/ <%= cita.getCosto() %></p>
        <form action="<%= request.getContextPath() %>/asistencia" method="post">
            <input type="hidden" name="accion" value="confirmar">
            <input type="hidden" name="dni" value="<%= dni %>">
            <button type="submit" class="btn btn-principal">Confirmar Asistencia y Emitir Ticket</button>
        </form>
    </div>
</div>
<% } %>

<% if (orden != null) { %>
<div class="card border-success shadow-sm" style="max-width: 360px;">
    <div class="card-header bg-success text-white fw-bold text-center">TICKET DE ORDEN DE ATENCIÓN</div>
    <div class="card-body text-center">
        <div class="text-muted small">Centro de Salud La Molina</div>
        <h1 class="display-4 fw-bold my-2">#<%= orden.getNumeroTicket() %></h1>
        <div><strong>Orden N.º:</strong> <%= orden.getIdOrdenAtencion() %></div>
        <div><strong>Origen:</strong> <%= orden.getOrigen() %></div>
        <div class="mt-2"><span class="badge bg-warning text-dark">Estado: <%= orden.getEstado() %> — Pasar a Triaje</span></div>
        <button type="button" class="btn btn-outline-secondary btn-sm mt-3" onclick="window.print()">Imprimir Ticket</button>
    </div>
</div>
<% } %>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>