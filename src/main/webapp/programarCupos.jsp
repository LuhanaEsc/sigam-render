<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="pe.edu.usil.sigam.bean.BeanCupo" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    String exito = (String) request.getAttribute("exito");
    String error = (String) request.getAttribute("error");
    List<BeanCupo> listaCupos = (List<BeanCupo>) request.getAttribute("listaCupos");
%>

<h4 class="fw-bold text-primary mb-3">Programar Cupos de Atención (CUS04)</h4>

<% if (exito != null && !exito.isBlank()) { %>
    <div class="alert alert-success py-2 mb-3"><%= exito %></div>
<% } %>

<% if (error != null && !error.isBlank()) { %>
    <div class="alert alert-danger py-2 mb-3"><%= error %></div>
<% } %>

<div class="row g-4">
    <!-- Nueva Programación -->
    <div class="col-lg-7">
        <div class="card card-sigam h-100">
            <div class="card-header bg-white fw-bold">
                Nueva Programación (Lunes a Sábado)
            </div>
            <div class="card-body">
                <form action="<%= request.getContextPath() %>/cupo" method="post">
                    <input type="hidden" name="accion" value="registrar">

                    <div class="row g-3">
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Consultorio *</label>
                            <select name="idConsultorio" class="form-select" required>
                                <option value="1">MG-1 - Medicina General 1</option>
                                <option value="2">MG-2 - Medicina General 2</option>
                                <option value="3">ENF-1 - Enfermería / Triaje</option>
                            </select>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">ID Médico Asignado *</label>
                            <input type="number" name="idMedico" class="form-control" min="1" required>
                        </div>

                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Fecha *</label>
                            <input type="date" name="fecha" class="form-control" required>
                        </div>

                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Turno (RN09) *</label>
                            <select name="turno" class="form-select" required>
                                <option value="Mañana">Mañana (7:00 a. m.)</option>
                                <option value="Tarde">Tarde (1:00 p. m.)</option>
                            </select>
                        </div>

                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Cupos Programados *</label>
                            <input type="number" name="cuposProgramados" class="form-control" min="1" max="50" required>
                        </div>
                    </div>

                    <div class="d-flex justify-content-end gap-2 mt-4">
                        <a href="<%= request.getContextPath() %>/cupo" class="btn btn-secondary">Cancelar</a>
                        <button type="submit" class="btn btn-principal">Guardar Programación</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- Modificar Cupos Existentes -->
    <div class="col-lg-5">
        <div class="card card-sigam h-100">
            <div class="card-header bg-white fw-bold">
                Modificar Cupos Existentes (ESC04-02)
            </div>
            <div class="card-body">
                <form action="<%= request.getContextPath() %>/cupo" method="post">
                    <input type="hidden" name="accion" value="actualizar">

                    <div class="mb-3">
                        <label class="form-label fw-semibold">ID Programación *</label>
                        <input type="number" name="idProgramacion" class="form-control" min="1" required>
                    </div>

                    <div class="mb-4">
                        <label class="form-label fw-semibold">Nueva Cantidad de Cupos *</label>
                        <input type="number" name="cuposProgramados" class="form-control" min="1" max="50" required>
                    </div>

                    <div class="d-flex justify-content-end">
                        <button type="submit" class="btn btn-principal">Actualizar Cupos</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<% if (listaCupos != null && !listaCupos.isEmpty()) { %>
<div class="card card-sigam mt-4">
    <div class="card-header bg-white fw-bold">Programaciones Registradas</div>
    <div class="card-body table-responsive">
        <table class="table table-sm table-hover align-middle mb-0">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Consultorio</th>
                    <th>Médico</th>
                    <th>Fecha</th>
                    <th>Turno</th>
                    <th>Programados</th>
                    <th>Asignadas</th>
                    <th>Disponibles</th>
                </tr>
            </thead>
            <tbody>
                <% for (BeanCupo c : listaCupos) {
                       int disponibles = c.getCuposProgramados() - c.getCitasAsignadas();
                %>
                <tr>
                    <td><%= c.getIdProgramacion() %></td>
                    <td><%= c.getIdConsultorio() %></td>
                    <td><%= c.getIdMedico() %></td>
                    <td><%= c.getFecha() %></td>
                    <td><%= c.getTurno() %></td>
                    <td><%= c.getCuposProgramados() %></td>
                    <td><%= c.getCitasAsignadas() %></td>
                    <td><%= disponibles %></td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>
<% } %>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>