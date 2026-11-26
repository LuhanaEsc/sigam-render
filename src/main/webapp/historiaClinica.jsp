<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, pe.edu.usil.sigam.bean.BeanHistorialItem" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    List<BeanHistorialItem> historial = (List<BeanHistorialItem>) request.getAttribute("historial");
    String dni = request.getParameter("dni") != null ? request.getParameter("dni") : "";
%>

<h4 class="fw-bold text-primary mb-3">Consultar Historia Clínica Única (CUS09)</h4>

<div class="card card-sigam mb-4">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/historia" method="post" class="row g-3 align-items-end">
            <div class="col-md-4">
                <label class="form-label fw-semibold">Buscar por DNI *</label>
                <input type="text" name="dni" class="form-control" value="<%= dni %>" pattern="\d{8}" maxlength="8" required>
            </div>
            <div class="col-md-8">
                <button type="submit" class="btn btn-principal">Consultar Historia</button>
            </div>
        </form>
    </div>
</div>

<% if (historial != null) { %>
<div class="card card-sigam">
    <div class="card-header bg-white fw-bold">Línea de Tiempo Clínica — DNI: <%= dni %></div>
    <div class="card-body">
        <% if (historial.isEmpty()) { %>
            <p class="text-muted mb-0">El paciente aún no registra atenciones previas en su historia clínica.</p>
        <% } else { %>
        <div class="table-responsive">
            <table class="table table-bordered table-hover align-middle">
                <thead class="table-light">
                    <tr>
                        <th>Fecha y Hora</th>
                        <th>Tipo de Registro</th>
                        <th>Diagnóstico / Resumen</th>
                        <th>Detalle Clínico</th>
                    </tr>
                </thead>
                <tbody>
                <% for (BeanHistorialItem h : historial) { %>
                    <tr>
                        <td><%= h.getFecha() %></td>
                        <td>
                            <span class="badge <%= "Atención".equals(h.getTipo()) ? "bg-primary" : ("Triaje".equals(h.getTipo()) ? "bg-info text-dark" : "bg-danger") %>">
                                <%= h.getTipo() %>
                            </span>
                        </td>
                        <td class="fw-semibold"><%= h.getResumen() %></td>
                        <td><%= h.getDetalle() %></td>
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