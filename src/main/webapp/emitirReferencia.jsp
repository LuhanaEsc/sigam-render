<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, pe.edu.usil.sigam.bean.BeanEstablecimiento, pe.edu.usil.sigam.bean.BeanReferencia" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    List<BeanEstablecimiento> establecimientos = (List<BeanEstablecimiento>) request.getAttribute("establecimientos");
    BeanReferencia ref = (BeanReferencia) request.getAttribute("referencia");
    String idAtencion = request.getParameter("idAtencion") != null ? request.getParameter("idAtencion") : "";
%>

<h4 class="fw-bold text-primary mb-3">Emitir Referencia Médica (CUS10)</h4>

<div class="card card-sigam mb-4">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/referencia" method="post">
            <input type="hidden" name="accion" value="emitir">
            <div class="row g-3">
                <div class="col-md-4">
                    <label class="form-label fw-semibold">ID Atención Médica *</label>
                    <input type="number" name="idAtencion" class="form-control" value="<%= idAtencion %>" min="1" required>
                </div>
                <div class="col-md-8">
                    <label class="form-label fw-semibold">Establecimiento de Destino *</label>
                    <select name="idEstablecimiento" class="form-select" required>
                        <option value="">-- Seleccione establecimiento --</option>
                        <% if (establecimientos != null) {
                            for (BeanEstablecimiento e : establecimientos) { %>
                                <option value="<%= e.getIdEstablecimiento() %>">
                                    <%= e.getNombre() %> (<%= e.getTipoEstablecimiento() %>)
                                </option>
                        <%  }
                           } else { %>
                            <option value="1">Hospital Nacional Hipólito Unanue</option>
                            <option value="2">Centro de Salud Mental Comunitario La Molina</option>
                        <% } %>
                    </select>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Motivo de la Referencia (máx. 500 caracteres) *</label>
                    <textarea name="motivo" class="form-control" rows="3" maxlength="500" required></textarea>
                </div>
            </div>

            <div class="d-flex justify-content-end gap-2 mt-4">
                <a href="<%= request.getContextPath() %>/AtencionMedica.jsp" class="btn btn-secondary">Cancelar</a>
                <button type="submit" class="btn btn-principal">Generar Referencia</button>
            </div>
        </form>
    </div>
</div>

<% if (ref != null) { %>
<div class="card border-success">
    <div class="card-header bg-success text-white fw-bold">Hoja de Referencia N.º <%= ref.getIdReferencia() %> Emitida</div>
    <div class="card-body">
        <p class="mb-1"><strong>Fecha:</strong> <%= ref.getFecha() %> | <strong>Estado:</strong> <%= ref.getEstado() %></p>
        <p class="mb-2"><strong>Motivo:</strong> <%= ref.getMotivo() %></p>
        <p class="text-muted small mb-3">Archivo generado en servidor: <%= ref.getDocumentoPdf() %></p>
        <button type="button" class="btn btn-outline-primary btn-sm" onclick="window.print()">Imprimir Hoja de Referencia</button>
    </div>
</div>
<% } %>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>