<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="pe.edu.usil.sigam.bean.BeanReporte" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    BeanReporte rep = (BeanReporte) request.getAttribute("reporte");
    String desde = request.getParameter("desde") != null ? request.getParameter("desde") : "";
    String hasta = request.getParameter("hasta") != null ? request.getParameter("hasta") : "";
%>

<h4 class="fw-bold text-primary mb-3">Reportes de Gestión - Medicina General (CUS11)</h4>

<div class="card card-sigam mb-4">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/reporte" method="post" class="row g-3 align-items-end">
            <div class="col-md-4">
                <label class="form-label fw-semibold">Fecha Inicial *</label>
                <input type="date" name="desde" class="form-control" value="<%= desde %>" required>
            </div>
            <div class="col-md-4">
                <label class="form-label fw-semibold">Fecha Final *</label>
                <input type="date" name="hasta" class="form-control" value="<%= hasta %>" required>
            </div>
            <div class="col-md-4 d-flex gap-2">
                <button type="submit" name="accion" value="consultar" class="btn btn-principal">Generar Reporte</button>
                <button type="submit" name="accion" value="exportar" class="btn btn-danger">Exportar PDF</button>
            </div>
        </form>
    </div>
</div>

<% if (rep != null) { %>
<div class="row g-3">
    <div class="col-md-3">
        <div class="card card-sigam text-center p-3">
            <div class="text-muted small">Citas Registradas</div>
            <h2 class="fw-bold text-primary mb-0"><%= rep.getTotalCitas() %></h2>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card card-sigam text-center p-3">
            <div class="text-muted small">Inasistencias</div>
            <h2 class="fw-bold text-danger mb-0"><%= rep.getTotalInasistencias() %></h2>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card card-sigam text-center p-3">
            <div class="text-muted small">Cupos Usados / Programados</div>
            <h2 class="fw-bold text-success mb-0"><%= rep.getCuposUsados() %> / <%= rep.getCuposProgramados() %></h2>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card card-sigam text-center p-3">
            <div class="text-muted small">Referencias Emitidas</div>
            <h2 class="fw-bold text-dark mb-0"><%= rep.getTotalReferencias() %></h2>
        </div>
    </div>
</div>
<% } %>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>