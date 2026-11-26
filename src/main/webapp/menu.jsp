<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    if (session.getAttribute("usuario") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<%@ include file="/WEB-INF/jspf/header.jspf" %>

<div class="mb-4">
    <h3 class="fw-bold text-primary">Bienvenido, <%= usuarioActual.getNombres() %> <%= usuarioActual.getApellidos() %></h3>
    <p class="text-muted">Seleccione un módulo habilitado para su perfil (<strong><%= rolActual %></strong>) en el servicio de Medicina General.</p>
</div>

<div class="row g-3">
    <% if ("Personal de admisión".equals(rolActual) || "Administrador".equals(rolActual)) { %>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Admisión y Registro</h5>
                <p class="card-text text-muted">Búsqueda por DNI, validación RENIEC/SIS y apertura de historia clínica única.</p>
                <a href="<%= request.getContextPath() %>/registrarPaciente.jsp" class="btn btn-principal btn-sm">Ir a Pacientes</a>
            </div>
        </div>
    </div>
    <% } %>

    <% if ("Personal de admisión".equals(rolActual) || "Paciente".equals(rolActual)) { %>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Reservar Cita Médica</h5>
                <p class="card-text text-muted">Consulta de cupos disponibles por turno y médico en Medicina General.</p>
                <a href="<%= request.getContextPath() %>/solicitarCita.jsp" class="btn btn-principal btn-sm">Solicitar Cita</a>
            </div>
        </div>
    </div>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Gestionar Citas</h5>
                <p class="card-text text-muted">Reprogramar fecha/turno o cancelar una cita vigente liberando el cupo.</p>
                <a href="<%= request.getContextPath() %>/gestionarCita.jsp" class="btn btn-principal btn-sm">Mis Citas</a>
            </div>
        </div>
    </div>
    <% } %>

    <% if ("Personal de admisión".equals(rolActual)) { %>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Confirmar Asistencia</h5>
                <p class="card-text text-muted">Validar llegada del paciente citado y emitir ticket de orden de atención.</p>
                <a href="<%= request.getContextPath() %>/confirmarAsistencia.jsp" class="btn btn-principal btn-sm">Confirmar Llegada</a>
            </div>
        </div>
    </div>
    <% } %>

    <% if ("Enfermero".equals(rolActual)) { %>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Atención Previa - Triaje</h5>
                <p class="card-text text-muted">Registro de signos vitales, cálculo de IMC y clasificación de prioridad.</p>
                <a href="<%= request.getContextPath() %>/triaje" class="btn btn-principal btn-sm">Ir a Cola de Triaje</a>
            </div>
        </div>
    </div>
    <% } %>

    <% if ("Médico".equals(rolActual)) { %>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Consulta Médica</h5>
                <p class="card-text text-muted">Evaluación clínica, diagnóstico CIE-10, tratamiento e indicaciones.</p>
                <a href="<%= request.getContextPath() %>/AtencionMedica.jsp" class="btn btn-principal btn-sm">Atender Paciente</a>
            </div>
        </div>
    </div>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Historia Clínica</h5>
                <p class="card-text text-muted">Consulta cronológica de atenciones, triajes y referencias del paciente.</p>
                <a href="<%= request.getContextPath() %>/historiaClinica.jsp" class="btn btn-principal btn-sm">Consultar Historia</a>
            </div>
        </div>
    </div>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Referencia Médica</h5>
                <p class="card-text text-muted">Derivación al Hospital Hipólito Unanue o CS Mental La Molina con PDF.</p>
                <a href="<%= request.getContextPath() %>/referencia" class="btn btn-principal btn-sm">Emitir Referencia</a>
            </div>
        </div>
    </div>
    <% } %>

    <% if ("Administrador".equals(rolActual)) { %>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Programación de Cupos</h5>
                <p class="card-text text-muted">Asignación de cupos diarios por consultorio, médico, fecha y turno.</p>
                <a href="<%= request.getContextPath() %>/programarCupos.jsp" class="btn btn-principal btn-sm">Programar Cupos</a>
            </div>
        </div>
    </div>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Reportes de Gestión</h5>
                <p class="card-text text-muted">Consolidado de citas, inasistencias, cupos usados y exportación a PDF.</p>
                <a href="<%= request.getContextPath() %>/generarReporte.jsp" class="btn btn-principal btn-sm">Ver Reportes</a>
            </div>
        </div>
    </div>
    <div class="col-md-6 col-lg-4">
        <div class="card card-sigam h-100">
            <div class="card-body">
                <h5 class="card-title fw-bold">Usuarios y Personal</h5>
                <p class="card-text text-muted">Administración de credenciales, roles y perfiles asistenciales (CMP/CEP).</p>
                <a href="<%= request.getContextPath() %>/usuario" class="btn btn-principal btn-sm">Gestionar Usuarios</a>
            </div>
        </div>
    </div>
    <% } %>
</div>

<%@ include file="/WEB-INF/jspf/footer.jspf" %>