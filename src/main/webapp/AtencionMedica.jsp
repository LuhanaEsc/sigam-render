<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="pe.edu.usil.sigam.bean.BeanPaciente" %>
<%@ page import="pe.edu.usil.sigam.bean.BeanTriaje" %>
<%@ page import="pe.edu.usil.sigam.bean.BeanHistorialItem" %>
<%
    String idOrdenBuscada = (String) request.getAttribute("idOrdenBuscada");
    BeanPaciente paciente = (BeanPaciente) request.getAttribute("paciente");
    BeanTriaje triaje = (BeanTriaje) request.getAttribute("triaje");
    String avisoTriaje = (String) request.getAttribute("avisoTriaje");
    String errorMsg = (String) request.getAttribute("error");
    String exitoMsg = (String) request.getAttribute("exito");
    @SuppressWarnings("unchecked")
    List<BeanHistorialItem> historia = (List<BeanHistorialItem>) request.getAttribute("historiaClinica");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Consulta de Medicina General (CUS08)</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; color: #1f2937; }
        h1 { color: #0b5ed7; margin-bottom: 16px; }
        .card { border: 1px solid #d1d5db; border-radius: 8px; padding: 16px; margin-bottom: 16px; background: #fff; }
        .form-row { display: flex; gap: 12px; align-items: flex-end; flex-wrap: wrap; }
        .field { display: flex; flex-direction: column; gap: 6px; }
        input[type="text"], input[type="number"], textarea {
            padding: 8px 10px; border: 1px solid #9ca3af; border-radius: 6px; font-size: 14px;
        }
        button {
            padding: 9px 16px; background: #0b5ed7; color: #fff; border: none;
            border-radius: 6px; cursor: pointer; font-size: 14px;
        }
        button:hover { background: #094db1; }
        .alert-error { background: #fee2e2; color: #991b1b; border: 1px solid #fca5a5; padding: 12px; border-radius: 6px; margin-bottom: 14px; }
        .alert-warn { background: #fef3c7; color: #92400e; border: 1px solid #fcd34d; padding: 12px; border-radius: 6px; margin-bottom: 14px; }
        .alert-ok { background: #dcfce7; color: #166534; border: 1px solid #86efac; padding: 12px; border-radius: 6px; margin-bottom: 14px; }
        .triaje-box { background: #e0f2fe; border: 1px solid #7dd3fc; padding: 14px; border-radius: 6px; margin-bottom: 16px; }
        .badge-prio { background: #dc2626; color: #fff; padding: 2px 8px; border-radius: 4px; font-weight: bold; }
        .paciente-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(190px, 1fr)); gap: 10px; }
        table { width: 100%; border-collapse: collapse; margin-top: 8px; }
        th, td { border: 1px solid #e5e7eb; padding: 8px 10px; text-align: left; font-size: 14px; }
        th { background: #f3f4f6; }
    </style>
</head>
<body>

    <h1>Consulta de Medicina General (CUS08)</h1>

    <% if (errorMsg != null) { %>
        <div class="alert-error"><%= errorMsg %></div>
    <% } %>

    <% if (exitoMsg != null) { %>
        <div class="alert-ok"><%= exitoMsg %></div>
    <% } %>

    <div class="card">
        <form action="<%= request.getContextPath() %>/AtencionServlet" method="post">
            <input type="hidden" name="accion" value="cargar">
            <div class="form-row">
                <div class="field">
                    <label for="idOrdenAtencion"><strong>ID Orden de Atención *</strong></label>
                    <input type="number" id="idOrdenAtencion" name="idOrdenAtencion" min="1" required
                           value="<%= idOrdenBuscada != null ? idOrdenBuscada : "" %>"
                           placeholder="Ej. 3">
                </div>
                <button type="submit">Cargar Atención</button>
            </div>
        </form>
    </div>

    <% if (paciente != null) { %>
        <div class="card">
            <h3>Datos del Paciente</h3>
            <div class="paciente-grid">
                <div><strong>DNI:</strong> <%= paciente.getDni() %></div>
                <div><strong>Nombres y Apellidos:</strong> <%= paciente.getNombres() %> <%= paciente.getApellidos() %></div>
                <div><strong>Sexo:</strong> <%= paciente.getSexo() != null ? paciente.getSexo() : "-" %></div>
                <div><strong>Fecha de Nacimiento:</strong> <%= paciente.getFechaNacimiento() != null ? paciente.getFechaNacimiento() : "-" %></div>
                <div><strong>Teléfono:</strong> <%= paciente.getTelefono() != null ? paciente.getTelefono() : "-" %></div>
                <div><strong>Condición:</strong> <%= paciente.getCondicion() != null ? paciente.getCondicion() : "-" %></div>
            </div>
        </div>
    <% } %>

    <% if (triaje != null) { %>
        <div class="triaje-box">
            <div>
                <strong>Signos Vitales (Triaje):</strong>
                Temp: <%= triaje.getTemperatura() %> °C |
                PA: <%= triaje.getPresionArterial() %> mmHg |
                FC: <%= triaje.getFrecuenciaCardiaca() %> lpm |
                Peso: <%= triaje.getPeso() %> kg |
                Talla: <%= triaje.getTalla() %> m |
                <span class="badge-prio">Prioridad <%= triaje.getPrioridad() %></span>
            </div>
            <div style="margin-top: 6px;">
                <strong>Síntomas:</strong> <%= triaje.getSintomas() %>
            </div>
        </div>
    <% } else if (avisoTriaje != null) { %>
        <div class="alert-warn"><%= avisoTriaje %></div>
    <% } %>

    <% if (paciente != null) { %>
        <div class="card">
            <h3>Historial Clínico</h3>
            <% if (historia != null && !historia.isEmpty()) { %>
                <table>
                    <thead>
                        <tr>
                            <th>Registro</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (BeanHistorialItem item : historia) { %>
                            <tr>
                                <td><%= item.toString() %></td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else { %>
                <p>No hay registros previos en la historia clínica para este paciente.</p>
            <% } %>
        </div>

        <div class="card">
            <h3>Registro de Atención Médica</h3>
            <form action="<%= request.getContextPath() %>/AtencionServlet" method="post">
                <input type="hidden" name="accion" value="guardar">
                <input type="hidden" name="idOrdenAtencion" value="<%= idOrdenBuscada %>">
                <input type="hidden" name="dni" value="<%= paciente.getDni() %>">

                <div class="form-row" style="margin-bottom: 12px;">
                    <div class="field" style="flex: 1;">
                        <label for="motivoConsulta"><strong>Motivo de Consulta *</strong></label>
                        <input type="text" id="motivoConsulta" name="motivoConsulta" required>
                    </div>
                    <div class="field">
                        <label for="cie10"><strong>Código Diagnóstico CIE-10 *</strong></label>
                        <input type="text" id="cie10" name="cie10" required placeholder="Ej. J00">
                    </div>
                </div>

                <div class="field" style="margin-bottom: 12px;">
                    <label for="tratamiento"><strong>Tratamiento *</strong></label>
                    <textarea id="tratamiento" name="tratamiento" rows="2" required></textarea>
                </div>

                <div class="field" style="margin-bottom: 12px;">
                    <label for="observaciones"><strong>Observaciones</strong></label>
                    <textarea id="observaciones" name="observaciones" rows="2"></textarea>
                </div>

                <button type="submit">Guardar Atención</button>
            </form>
        </div>
    <% } %>

</body>
</html>