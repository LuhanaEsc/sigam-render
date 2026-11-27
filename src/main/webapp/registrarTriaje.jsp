<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>SIGAM — Cola y Registro de Triaje (CUS07)</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f4f6f9; color: #1f2937; }
        .layout { display: flex; min-height: 100vh; }
        .sidebar { width: 220px; background: #ffffff; border-right: 1px solid #e5e7eb; padding: 20px; }
        .sidebar a { display: block; padding: 8px 10px; color: #374151; text-decoration: none; border-radius: 6px; margin-bottom: 6px; }
        .sidebar a.active { background: #e8f0fe; color: #1d4ed8; font-weight: bold; }
        .content { flex: 1; padding: 24px 32px; }
        .alert { padding: 12px 16px; border-radius: 6px; margin-bottom: 18px; }
        .alert-success { background: #d1fae5; color: #065f46; border: 1px solid #a7f3d0; }
        .alert-danger { background: #fee2e2; color: #991b1b; border: 1px solid #fecaca; }
        .alert-warning { background: #fef3c7; color: #92400e; border: 1px solid #fde68a; }
        .grid { display: grid; grid-template-columns: 1fr 1.4fr; gap: 24px; align-items: start; }
        .card { background: #ffffff; border: 1px solid #d1d5db; border-radius: 6px; overflow: hidden; }
        .card-header { padding: 12px 16px; font-weight: bold; border-bottom: 1px solid #e5e7eb; display: flex; justify-content: space-between; align-items: center; }
        .card-body { padding: 16px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 10px; border-bottom: 1px solid #e5e7eb; text-align: left; font-size: 14px; }
        .empty-msg { text-align: center; color: #6b7280; padding: 24px 10px; }
        .form-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 14px; }
        .form-group { margin-bottom: 14px; }
        .form-group label { display: block; font-size: 13px; font-weight: 600; margin-bottom: 5px; }
        .form-control { width: 100%; box-sizing: border-box; padding: 8px 10px; border: 1px solid #cbd5e1; border-radius: 4px; font-size: 14px; }
        .form-control.is-invalid { border-color: #dc2626; background: #fef2f2; }
        .badge-imc { background: #e0f2fe; color: #0369a1; font-size: 12px; padding: 4px 10px; border-radius: 12px; }
        .actions { display: flex; justify-content: flex-end; gap: 10px; margin-top: 10px; }
        .btn { padding: 9px 16px; border: none; border-radius: 4px; font-size: 14px; cursor: pointer; }
        .btn-secondary { background: #6b7280; color: #fff; }
        .btn-primary { background: #0d47a1; color: #fff; }
        .btn:disabled { opacity: 0.5; cursor: not-allowed; }
    </style>
</head>
<body>
<div class="layout">
    <aside class="sidebar">
        <a href="${pageContext.request.contextPath}/inicio">Inicio</a>
        <div style="font-size:11px; color:#6b7280; margin:14px 0 6px; font-weight:bold;">ATENCIÓN PREVIA</div>
        <a href="${pageContext.request.contextPath}/triaje" class="active">Cola y Triaje</a>
    </aside>

    <main class="content">
        <c:if test="${not empty exito}">
            <div class="alert alert-success"><strong>Confirmación:</strong> ${exito}</div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger"><strong>Aviso:</strong> ${error}</div>
        </c:if>
        <c:if test="${empty cola}">
            <div class="alert alert-warning">
                No es posible registrar triaje porque no hay pacientes en la cola de espera de hoy.
            </div>
        </c:if>

        <h2 style="color:#0d47a1; margin-top:0;">Atención Previa: Cola y Registro de Triaje (CUS07)</h2>

        <div class="grid">
            <div class="card">
                <div class="card-header">Cola de Pacientes en Espera (Hoy)</div>
                <div class="card-body" style="padding:0;">
                    <table>
                        <thead>
                        <tr>
                            <th>Ticket</th>
                            <th>Orden</th>
                            <th>Origen</th>
                            <th>Acción</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:choose>
                            <c:when test="${empty cola}">
                                <tr>
                                    <td colspan="4" class="empty-msg">Sin pacientes en espera.</td>
                                </tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="item" items="${cola}">
                                    <tr>
                                        <td>${item.numeroTicket}</td>
                                        <td>#${item.idOrdenAtencion}</td>
                                        <td>${item.origen}</td>
                                        <td>
                                            <button type="button" class="btn btn-primary"
                                                    style="padding:5px 10px; font-size:12px;"
                                                    data-orden="${item.idOrdenAtencion}"
                                                    onclick="seleccionarOrden(this)">
                                                Atender
                                            </button>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                        </tbody>
                    </table>
                </div>
            </div>

            <div class="card">
                <div class="card-header">
                    <span>Signos Vitales y Medidas Antropométricas</span>
                    <c:if test="${not empty imc}">
                        <span class="badge-imc">Último IMC calculado: ${imc} kg/m²</span>
                    </c:if>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/triaje" method="post">
                        <input type="hidden" name="accion" value="registrar">

                        <div class="form-grid">
                            <div class="form-group">
                                <label for="idOrdenAtencion">ID Orden Atención *</label>
                                <input type="number" id="idOrdenAtencion" name="idOrdenAtencion"
                                       class="form-control" required min="1"
                                       value="${param.idOrdenAtencion}"
                                       ${empty cola ? 'disabled' : ''}>
                            </div>

                            <div class="form-group">
                                <label for="temperatura">Temperatura (°C) *</label>
                                <input type="number" step="0.1" id="temperatura" name="temperatura"
                                       class="form-control ${camposFueraDeRango.contains('temperatura') ? 'is-invalid' : ''}"
                                       required value="${param.temperatura}"
                                       ${empty cola ? 'disabled' : ''}>
                            </div>

                            <div class="form-group">
                                <label for="presionArterial">Presión Arterial (mmHg) *</label>
                                <input type="text" id="presionArterial" name="presionArterial"
                                       class="form-control ${camposFueraDeRango.contains('presionArterial') ? 'is-invalid' : ''}"
                                       placeholder="120/80" required value="${param.presionArterial}"
                                       ${empty cola ? 'disabled' : ''}>
                            </div>

                            <div class="form-group">
                                <label for="frecuenciaCardiaca">Frec. Cardíaca (lpm) *</label>
                                <input type="number" id="frecuenciaCardiaca" name="frecuenciaCardiaca"
                                       class="form-control ${camposFueraDeRango.contains('frecuenciaCardiaca') ? 'is-invalid' : ''}"
                                       required value="${param.frecuenciaCardiaca}"
                                       ${empty cola ? 'disabled' : ''}>
                            </div>

                            <div class="form-group">
                                <label for="peso">Peso (kg) *</label>
                                <input type="number" step="0.01" id="peso" name="peso"
                                       class="form-control ${camposFueraDeRango.contains('peso') ? 'is-invalid' : ''}"
                                       required value="${param.peso}"
                                       ${empty cola ? 'disabled' : ''}>
                            </div>

                            <div class="form-group">
                                <label for="talla">Talla (m) *</label>
                                <input type="number" step="0.01" id="talla" name="talla"
                                       class="form-control ${camposFueraDeRango.contains('talla') ? 'is-invalid' : ''}"
                                       required value="${param.talla}"
                                       ${empty cola ? 'disabled' : ''}>
                            </div>
                        </div>

                        <div class="form-group">
                            <label for="sintomas">Síntomas Reportados</label>
                            <textarea id="sintomas" name="sintomas" rows="3"
                                      class="form-control" ${empty cola ? 'disabled' : ''}>${param.sintomas}</textarea>
                        </div>

                        <div class="form-group">
                            <label for="prioridad">Prioridad de Atención</label>
                            <select id="prioridad" name="prioridad" class="form-control" ${empty cola ? 'disabled' : ''}>
                                <option value="" ${empty param.prioridad ? 'selected' : ''}>
                                    Automática según signos vitales
                                </option>
                                <option value="I" ${param.prioridad == 'I' ? 'selected' : ''}>I</option>
                                <option value="II" ${param.prioridad == 'II' ? 'selected' : ''}>II</option>
                                <option value="III" ${param.prioridad == 'III' ? 'selected' : ''}>III</option>
                            </select>
                        </div>

                        <c:if test="${not empty camposFueraDeRango}">
                            <div class="form-group">
                                <label>
                                    <input type="checkbox" name="confirmarValores" value="si">
                                    Confirmo que los valores fuera de rango han sido verificados.
                                </label>
                            </div>
                        </c:if>

                        <div class="actions">
                            <button type="reset" class="btn btn-secondary" ${empty cola ? 'disabled' : ''}>Cancelar</button>
                            <button type="submit" class="btn btn-primary" ${empty cola ? 'disabled' : ''}>Guardar Triaje</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </main>
</div>

<script>
    function seleccionarOrden(btn) {
        const idOrden = btn.getAttribute('data-orden');
        const inputOrden = document.getElementById('idOrdenAtencion');
        if (inputOrden) {
            inputOrden.value = idOrden;
            inputOrden.focus();
        }
    }
</script>
</body>
</html>