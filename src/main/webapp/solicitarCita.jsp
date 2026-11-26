<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, pe.edu.usil.sigam.bean.BeanCupo" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    List<BeanCupo> agenda = (List<BeanCupo>) request.getAttribute("agenda");
    String dni = request.getParameter("dni") != null ? request.getParameter("dni") : "";
%>

<h4 class="fw-bold text-primary mb-3">Solicitar Cita de Medicina General (CUS05)</h4>

<div class="card card-sigam mb-4">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/cita" method="post" class="row g-3 align-items-end">
            <input type="hidden" name="accion" value="consultarAgenda">
            <div class="col-md-4">
                <label class="form-label fw-semibold">DNI del Paciente (8 dígitos) *</label>
                <input type="text" name="dni" class="form-control" value="<%= dni %>" pattern="\d{8}" maxlength="8" required>
            </div>
            <div class="col-md-8">
                <button type="submit" class="btn btn-principal">Consultar Cupos Disponibles</button>
            </div>
        </form>
    </div>
</div>

<% if (agenda != null) { %>
<div class="card card-sigam">
    <div class="card-header bg-white fw-bold">Agenda Disponible (Próximos 7 días)</div>
    <div class="card-body">
        <% if (agenda.isEmpty()) { %>
            <div class="alert alert-warning mb-0">No hay cupos disponibles en los próximos 7 días.</div>
        <% } else { %>
        <form action="<%= request.getContextPath() %>/cita" method="post">
            <input type="hidden" name="accion" value="confirmar">
            <input type="hidden" name="dni" value="<%= dni %>">
            <div class="table-responsive">
                <table class="table table-bordered table-hover align-middle">
                    <thead class="table-light">
                        <tr>
                            <th>Seleccionar</th>
                            <th>Fecha</th>
                            <th>Turno</th>
                            <th>Consultorio</th>
                            <th>Médico (ID)</th>
                            <th>Cupos Libres</th>
                        </tr>
                    </thead>
                    <tbody>
                    <% for (BeanCupo c : agenda) {
                        int libres = c.getCuposProgramados() - c.getCitasAsignadas(); %>
                        <tr>
                            <td class="text-center">
                                <input type="radio" name="idProgramacion" value="<%= c.getIdProgramacion() %>" required>
                            </td>
                            <td><%= c.getFecha() %></td>
                            <td><%= c.getTurno() %></td>
                            <td>Consultorio <%= c.getIdConsultorio() %></td>
                            <td>Médico #<%= c.getIdMedico() %></td>
                            <td><span class="badge bg-success"><%= libres %> disponibles</span></td>
                        </tr>
                    <% } %>
                    </tbody>
                </table>
            </div>
            <div class="d-flex justify-content-end gap-2 mt-3">
                <a href="<%= request.getContextPath() %>/solicitarCita.jsp" class="btn btn-secondary">Cancelar</a>
                <button type="submit" class="btn btn-principal">Confirmar Cita</button>
            </div>
        </form>
        <% } %>
    </div>
</div>
<% } %>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>