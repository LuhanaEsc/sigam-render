<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="pe.edu.usil.sigam.bean.BeanPaciente" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    BeanPaciente p = (BeanPaciente) request.getAttribute("paciente");
    String aviso = (String) request.getAttribute("aviso");
    String exito = (String) request.getAttribute("exito");
    String error = (String) request.getAttribute("error");
    String dniBuscado = (String) request.getAttribute("dniBuscado");

    String condicionSis = (String) request.getAttribute("condicionSis");
    if (condicionSis == null && p != null) condicionSis = p.getCondicionSis();
    if (condicionSis == null) condicionSis = "Pendiente";

    boolean esExistente = (p != null && p.getIdPaciente() > 0);
    String dniParam = request.getParameter("dni");
    String dniVal = (p != null && p.getDni() != null)
            ? p.getDni()
            : (dniBuscado != null && !dniBuscado.isBlank()
                ? dniBuscado
                : (dniParam != null ? dniParam.trim() : ""));
    String estadoVal = (p != null && p.getEstadoValidacion() != null) ? p.getEstadoValidacion() : "No validado";
%>

<h4 class="fw-bold text-primary mb-3">Registrar / Actualizar Paciente (CUS01 - CUS02 - CUS03)</h4>

<div class="card card-sigam mb-4">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/paciente" method="post" class="row g-3 align-items-end">
            <div class="col-md-4">
                <label class="form-label fw-semibold">DNI del Paciente (8 dígitos) *</label>
                <input type="text" name="dni" class="form-control" value="<%= dniVal %>" pattern="\d{8}" maxlength="8" required>
            </div>
            <div class="col-md-8 d-flex flex-wrap gap-2">
                <button type="submit" name="accion" value="buscar" class="btn btn-outline-primary">
                    Buscar en Sistema
                </button>
                <button type="submit" name="accion" value="validarIdentidad" class="btn btn-principal">
                    Validar RENIEC y SIS
                </button>
            </div>
        </form>
    </div>
</div>

<% if (aviso != null && !aviso.isBlank()) { %>
    <div class="alert alert-warning py-2 mb-3"><%= aviso %></div>
<% } %>

<% if (exito != null && !exito.isBlank()) { %>
    <div class="alert alert-success py-2 mb-3"><%= exito %></div>
<% } %>

<% if (error != null && !error.isBlank()) { %>
    <div class="alert alert-danger py-2 mb-3"><%= error %></div>
<% } %>

<div class="card card-sigam">
    <div class="card-header bg-white d-flex justify-content-between align-items-center">
        <span class="fw-bold">Datos del Paciente</span>
        <div>
            <span class="badge <%= "Validado".equals(estadoVal) ? "bg-success" : "bg-warning text-dark" %> me-1">
                RENIEC: <%= estadoVal %>
            </span>
            <span class="badge <%= "Vigente".equals(condicionSis) ? "bg-success" : ("No vigente".equals(condicionSis) ? "bg-secondary" : "bg-warning text-dark") %>">
                SIS: <%= condicionSis %>
            </span>
        </div>
    </div>
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/paciente" method="post">
            <input type="hidden" name="accion" value="<%= esExistente ? "actualizar" : "registrar" %>">
            <input type="hidden" name="dni" value="<%= dniVal %>">
            <input type="hidden" name="estadoValidacion" value="<%= estadoVal %>">
            <input type="hidden" name="condicionSis" value="<%= condicionSis %>">
            <% if (esExistente && p.getSexo() != null) { %>
                <input type="hidden" name="sexo" value="<%= p.getSexo() %>">
            <% } %>

            <div class="row g-3">
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Nombres *</label>
                    <input type="text" name="nombres" class="form-control"
                           value="<%= p != null && p.getNombres() != null ? p.getNombres() : "" %>"
                           <%= esExistente ? "readonly" : "required" %>>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Apellidos *</label>
                    <input type="text" name="apellidos" class="form-control"
                           value="<%= p != null && p.getApellidos() != null ? p.getApellidos() : "" %>"
                           <%= esExistente ? "readonly" : "required" %>>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Fecha de Nacimiento *</label>
                    <input type="date" name="fechaNacimiento" class="form-control"
                           value="<%= p != null && p.getFechaNacimiento() != null ? p.getFechaNacimiento().toString() : "" %>"
                           <%= esExistente ? "readonly" : "required" %>>
                </div>

                <div class="col-md-3">
                    <label class="form-label fw-semibold">Sexo *</label>
                    <select name="sexo" class="form-select" <%= esExistente ? "disabled" : "required" %>>
                        <option value="M" <%= p != null && "M".equals(p.getSexo()) ? "selected" : "" %>>Masculino</option>
                        <option value="F" <%= p != null && "F".equals(p.getSexo()) ? "selected" : "" %>>Femenino</option>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label fw-semibold">Teléfono (9 dígitos) *</label>
                    <input type="text" name="telefono" class="form-control" pattern="\d{9}" maxlength="9"
                           value="<%= p != null && p.getTelefono() != null ? p.getTelefono() : "" %>" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Correo Electrónico</label>
                    <input type="email" name="correo" class="form-control"
                           value="<%= p != null && p.getCorreo() != null ? p.getCorreo() : "" %>">
                </div>

                <div class="col-md-8">
                    <label class="form-label fw-semibold">Dirección *</label>
                    <input type="text" name="direccion" class="form-control"
                           value="<%= p != null && p.getDireccion() != null ? p.getDireccion() : "" %>" required>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Cobertura / Tarifa (RN07)</label>
                    <input type="text" class="form-control bg-light" readonly
                           value="<%= "Vigente".equals(condicionSis) ? "SIS Vigente - S/ 0.00" : "Tarifa Servicio - S/ 5.00" %>">
                </div>
            </div>

            <div class="d-flex justify-content-end gap-2 mt-4">
                <a href="<%= request.getContextPath() %>/registrarPaciente.jsp" class="btn btn-secondary">Cancelar</a>
                <button type="submit" class="btn btn-principal">
                    <%= esExistente ? "Actualizar Datos" : "Guardar y Aperturar Historia" %>
                </button>
            </div>
        </form>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>