<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, pe.edu.usil.sigam.bean.BeanCita" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    List<BeanCita> citas = (List<BeanCita>) request.getAttribute("citas");
    String dni = request.getParameter("dni") != null ? request.getParameter("dni") : "";
%>

<h4 class="fw-bold text-primary mb-3">Reprogramar o Cancelar Cita (CUS06)</h4>

<div class="card card-sigam mb-4">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/cita" method="post" class="row g-3 align-items-end">
            <input type="hidden" name="accion" value="listarVigentes">
            <div class="col-md-4">
                <label class="form-label fw-semibold">DNI del Paciente *</label>
                <input type="text" name="dni" class="form-control" value="<%= dni %>" pattern="\d{8}" maxlength="8" required>
            </div>
            <div class="col-md-8">
                <button type="submit" class="btn btn-principal">Buscar Citas Vigentes</button>
            </div>
        </form>
    </div>
</div>

<% if (citas != null) { %>
<div class="card card-sigam">
    <div class="card-header bg-white fw-bold">Citas Vigentes</div>
    <div class="card-body">
        <% if (citas.isEmpty()) { %>
            <p class="text-muted mb-0">El paciente no cuenta con citas vigentes programadas.</p>
        <% } else { %>
        <div class="table-responsive">
            <table class="table table-bordered align-middle">
                <thead class="table-light">
                    <tr>
                        <th>N.º Cita</th>
                        <th>Fecha</th>
                        <th>Turno</th>
                        <th>Costo</th>
                        <th>Estado</th>
                        <th>Reprogramar (ID Programación)</th>
                        <th>Cancelar</th>
                    </tr>
                </thead>
                <tbody>
                <% for (BeanCita c : citas) { %>
                    <tr>
                        <td>#<%= c.getIdCita() %></td>
                        <td><%= c.getFecha() %></td>
                        <td><%= c.getTurno() %></td>
                        <td>S/ <%= c.getCosto() %></td>
                        <td><span class="badge bg-primary"><%= c.getEstado() %></span></td>
                        <td>
                            <form action="<%= request.getContextPath() %>/cita" method="post" class="d-flex gap-2">
                                <input type="hidden" name="accion" value="reprogramar">
                                <input type="hidden" name="dni" value="<%= dni %>">
                                <input type="hidden" name="idCita" value="<%= c.getIdCita() %>">
                                <input type="number" name="idProgramacion" class="form-control form-control-sm"
                                       placeholder="ID Prog." min="1" required style="width: 110px;">
                                <button type="submit" class="btn btn-warning btn-sm">Reprogramar</button>
                            </form>
                        </td>
                        <td>
                            <form action="<%= request.getContextPath() %>/cita" method="post"
                                  onsubmit="return confirm('¿Está seguro de cancelar la cita #<%= c.getIdCita() %>? El cupo quedará libre.');">
                                <input type="hidden" name="accion" value="cancelar">
                                <input type="hidden" name="dni" value="<%= dni %>">
                                <input type="hidden" name="idCita" value="<%= c.getIdCita() %>">
                                <button type="submit" class="btn btn-danger btn-sm">Cancelar Cita</button>
                            </form>
                        </td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        </div>
        <% } %>
    </div>
</div>
<% } %>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>