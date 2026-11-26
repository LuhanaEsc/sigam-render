<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, java.math.BigDecimal, pe.edu.usil.sigam.bean.BeanOrdenAtencion" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    List<BeanOrdenAtencion> cola = (List<BeanOrdenAtencion>) request.getAttribute("cola");
    List<String> fuera = (List<String>) request.getAttribute("camposFueraDeRango");
    BigDecimal imc = (BigDecimal) request.getAttribute("imc");
    String ordenSel = request.getParameter("idOrdenAtencion") != null ? request.getParameter("idOrdenAtencion") : "";
%>

<h4 class="fw-bold text-primary mb-3">Atención Previa: Cola y Registro de Triaje (CUS07)</h4>

<div class="row g-4">
    <div class="col-lg-5">
        <div class="card card-sigam">
            <div class="card-header bg-white fw-bold">Cola de Pacientes en Espera (Hoy)</div>
            <div class="card-body p-0">
                <table class="table table-hover mb-0 align-middle">
                    <thead class="table-light">
                        <tr>
                            <th>Ticket</th>
                            <th>Orden</th>
                            <th>Origen</th>
                            <th>Acción</th>
                        </tr>
                    </thead>
                    <tbody>
                    <% if (cola == null || cola.isEmpty()) { %>
                        <tr><td colspan="4" class="text-center text-muted py-3">Sin pacientes en espera.</td></tr>
                    <% } else {
                        for (BeanOrdenAtencion o : cola) { %>
                        <tr>
                            <td class="fw-bold">#<%= o.getNumeroTicket() %></td>
                            <td><%= o.getIdOrdenAtencion() %></td>
                            <td><%= o.getOrigen() %></td>
                            <td>
                                <a href="<%= request.getContextPath() %>/triaje?idOrdenAtencion=<%= o.getIdOrdenAtencion() %>"
                                   class="btn btn-sm btn-outline-primary">Seleccionar</a>
                            </td>
                        </tr>
                    <%  }
                       } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <div class="col-lg-7">
        <div class="card card-sigam">
            <div class="card-header bg-white d-flex justify-content-between align-items-center">
                <span class="fw-bold">Signos Vitales y Medidas Antropométricas</span>
                <% if (imc != null) { %>
                    <span class="badge bg-info text-dark">Último IMC calculado: <%= imc %> kg/m²</span>
                <% } %>
            </div>
            <div class="card-body">
                <form action="<%= request.getContextPath() %>/triaje" method="post">
                    <input type="hidden" name="accion" value="registrar">
                    <div class="row g-3">
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">ID Orden Atención *</label>
                            <input type="number" name="idOrdenAtencion" class="form-control" value="<%= ordenSel %>" required>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Temperatura (°C) *</label>
                            <input type="number" step="0.1" name="temperatura"
                                   value="<%= request.getParameter("temperatura") != null ? request.getParameter("temperatura") : "36.8" %>"
                                   class="form-control <%= fuera != null && fuera.contains("temperatura") ? "campo-error" : "" %>" required>
                            <% if (fuera != null && fuera.contains("temperatura")) { %>
                                <div class="texto-validacion">Fuera de rango (34 - 42 °C)</div>
                            <% } %>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Presión Arterial (mmHg) *</label>
                            <input type="text" name="presionArterial" placeholder="120/80"
                                   value="<%= request.getParameter("presionArterial") != null ? request.getParameter("presionArterial") : "120/80" %>"
                                   class="form-control <%= fuera != null && fuera.contains("presionArterial") ? "campo-error" : "" %>" required>
                            <% if (fuera != null && fuera.contains("presionArterial")) { %>
                                <div class="texto-validacion">Formato inválido (ej. 120/80)</div>
                            <% } %>
                        </div>

                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Frec. Cardíaca (lpm) *</label>
                            <input type="number" name="frecuenciaCardiaca"
                                   value="<%= request.getParameter("frecuenciaCardiaca") != null ? request.getParameter("frecuenciaCardiaca") : "76" %>"
                                   class="form-control <%= fuera != null && fuera.contains("frecuenciaCardiaca") ? "campo-error" : "" %>" required>
                            <% if (fuera != null && fuera.contains("frecuenciaCardiaca")) { %>
                                <div class="texto-validacion">Fuera de rango (40 - 180 lpm)</div>
                            <% } %>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Peso (kg) *</label>
                            <input type="number" step="0.1" name="peso"
                                   value="<%= request.getParameter("peso") != null ? request.getParameter("peso") : "" %>"
                                   class="form-control <%= fuera != null && fuera.contains("peso") ? "campo-error" : "" %>" required>
                            <% if (fuera != null && fuera.contains("peso")) { %>
                                <div class="texto-validacion">Fuera de rango (2 - 300 kg)</div>
                            <% } %>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label fw-semibold">Talla (m) *</label>
                            <input type="number" step="0.01" name="talla" placeholder="1.70"
                                   value="<%= request.getParameter("talla") != null ? request.getParameter("talla") : "" %>"
                                   class="form-control <%= fuera != null && fuera.contains("talla") ? "campo-error" : "" %>" required>
                            <% if (fuera != null && fuera.contains("talla")) { %>
                                <div class="texto-validacion">Fuera de rango (0.40 - 2.50 m)</div>
                            <% } %>
                        </div>

                        <div class="col-12">
                            <label class="form-label fw-semibold">Síntomas Reportados</label>
                            <textarea name="sintomas" class="form-control" rows="2"><%= request.getParameter("sintomas") != null ? request.getParameter("sintomas") : "" %></textarea>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">Prioridad de Atención</label>
                            <select name="prioridad" class="form-select">
                                <option value="">Automática según signos vitales</option>
                                <option value="I">Prioridad I (Alta)</option>
                                <option value="II">Prioridad II (Media)</option>
                                <option value="III">Prioridad III (Baja)</option>
                            </select>
                        </div>

                        <% if (fuera != null && !fuera.isEmpty()) { %>
                        <div class="col-12">
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" name="confirmarValores" value="si" id="chkConfirmar">
                                <label class="form-check-label text-danger fw-semibold" for="chkConfirmar">
                                    Confirmo que los valores fuera de rango fueron verificados clínicamente.
                                </label>
                            </div>
                        </div>
                        <% } %>
                    </div>

                    <div class="d-flex justify-content-end gap-2 mt-4">
                        <a href="<%= request.getContextPath() %>/triaje" class="btn btn-secondary">Cancelar</a>
                        <button type="submit" class="btn btn-principal">Guardar Triaje</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>