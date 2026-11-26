<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, pe.edu.usil.sigam.bean.BeanRol" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<%
    List<BeanRol> roles = (List<BeanRol>) request.getAttribute("roles");
%>
<h4 class="fw-bold text-primary mb-3">Gestionar Usuarios y Roles (CUS13)</h4>

<div class="card card-sigam">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/usuario" method="post">
            <input type="hidden" name="accion" value="registrar">
            <div class="row g-3">
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Código de Usuario *</label>
                    <input type="text" name="codigoUsuario" class="form-control" maxlength="20" required>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">DNI (8 dígitos) *</label>
                    <input type="text" name="dni" class="form-control" pattern="\d{8}" maxlength="8" required>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Rol Asignado *</label>
                    <select name="idRol" class="form-select" required>
                        <option value="">-- Seleccione rol --</option>
                        <% if (roles != null) {
                            for (BeanRol r : roles) { %>
                                <option value="<%= r.getIdRol() %>"><%= r.getNombre() %> (<%= r.getCodigoRol() %>)</option>
                        <%  }
                           } %>
                    </select>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Nombres *</label>
                    <input type="text" name="nombres" class="form-control" maxlength="100" required>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Apellidos *</label>
                    <input type="text" name="apellidos" class="form-control" maxlength="100" required>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-semibold">Contraseña Inicial (mín. 8 caracteres) *</label>
                    <input type="password" name="clave" class="form-control" minlength="8" required>
                </div>
            </div>

            <div class="d-flex justify-content-end gap-2 mt-4">
                <a href="<%= request.getContextPath() %>/menu.jsp" class="btn btn-secondary">Cancelar</a>
                <button type="submit" class="btn btn-principal">Guardar Usuario</button>
            </div>
        </form>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>