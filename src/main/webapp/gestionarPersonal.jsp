<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>

<h4 class="fw-bold text-primary mb-3">Gestionar Perfil Asistencial y Administrativo (CUS14)</h4>

<div class="card card-sigam">
    <div class="card-body">
        <form action="<%= request.getContextPath() %>/personal" method="post">
            <input type="hidden" name="accion" value="registrar">
            <div class="row g-3">
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Código de Usuario Existente *</label>
                    <input type="text" name="codigoUsuario" class="form-control" placeholder="Ej. MED001" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Tipo de Personal *</label>
                    <select name="tipoPersonal" id="tipoPersonal" class="form-select" onchange="actualizarCamposPerfil()" required>
                        <option value="Medico">Médico (Rol MED)</option>
                        <option value="Enfermero">Enfermero (Rol ENF)</option>
                        <option value="PersonalAdmision">Personal de Admisión (Rol ADM)</option>
                        <option value="Administrador">Administrador (Rol ADMIN)</option>
                    </select>
                </div>

                <div class="col-md-6" id="grupoColegiatura">
                    <label class="form-label fw-semibold" id="lblColegiatura">N.º Colegiatura (CMP / CEP) *</label>
                    <input type="text" name="numeroColegiatura" class="form-control" maxlength="10">
                </div>

                <div class="col-md-6 d-none" id="grupoTurno">
                    <label class="form-label fw-semibold">Turno de Trabajo *</label>
                    <select name="turno" class="form-select">
                        <option value="Mañana">Mañana (7:00 a. m. - 1:00 p. m.)</option>
                        <option value="Tarde">Tarde (1:00 p. m. - 7:00 p. m.)</option>
                    </select>
                </div>

                <div class="col-md-6 d-none" id="grupoCargo">
                    <label class="form-label fw-semibold">Cargo Administrativo *</label>
                    <input type="text" name="cargo" class="form-control" maxlength="50" placeholder="Ej. Jefe de Admisión">
                </div>
            </div>

            <div class="d-flex justify-content-end gap-2 mt-4">
                <a href="<%= request.getContextPath() %>/menu.jsp" class="btn btn-secondary">Cancelar</a>
                <button type="submit" class="btn btn-principal">Guardar Perfil</button>
            </div>
        </form>
    </div>
</div>

<script>
function actualizarCamposPerfil() {
    const tipo = document.getElementById('tipoPersonal').value;
    document.getElementById('grupoColegiatura').classList.toggle('d-none', tipo !== 'Medico' && tipo !== 'Enfermero');
    document.getElementById('grupoTurno').classList.toggle('d-none', tipo !== 'PersonalAdmision');
    document.getElementById('grupoCargo').classList.toggle('d-none', tipo !== 'Administrador');
    document.getElementById('lblColegiatura').textContent = (tipo === 'Medico') ? 'N.º CMP *' : 'N.º CEP *';
}
</script>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>