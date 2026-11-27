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
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>SIGAM - Consulta de Medicina General (CUS08)</title>
    <style>
        :root {
            --bg-page: #f4f7fb;
            --bg-card: #ffffff;
            --primary: #0f4c81;
            --primary-hover: #0b3961;
            --text-main: #1e293b;
            --text-muted: #64748b;
            --border: #cbd5e1;
        }
        * { box-sizing: border-box; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: var(--bg-page);
            color: var(--text-main);
            margin: 0;
            padding: 24px 16px;
        }
        .container { max-width: 980px; margin: 0 auto; }
        .page-header {
            background: var(--primary);
            color: #fff;
            padding: 18px 24px;
            border-radius: 10px;
            margin-bottom: 20px;
            box-shadow: 0 2px 6px rgba(15, 76, 129, 0.15);
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: 14px;
            flex-wrap: wrap;
        }
        .page-header h1 { margin: 0; font-size: 22px; font-weight: 600; }
        .page-header p { margin: 4px 0 0; font-size: 13px; color: #dbeafe; }
        .btn-back {
            display: inline-block;
            padding: 9px 15px;
            background: rgba(255, 255, 255, 0.14);
            color: #fff;
            text-decoration: none;
            border: 1px solid rgba(255, 255, 255, 0.35);
            border-radius: 7px;
            font-size: 13px;
            font-weight: 600;
            white-space: nowrap;
        }
        .btn-back:hover {
            background: rgba(255, 255, 255, 0.25);
        }
        .card {
            background: var(--bg-card);
            border: 1px solid var(--border);
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 18px;
            box-shadow: 0 1px 3px rgba(15, 23, 42, 0.05);
        }
        .card h3 {
            margin: 0 0 14px;
            font-size: 17px;
            color: var(--primary);
            border-bottom: 1px solid #e2e8f0;
            padding-bottom: 8px;
        }
        .form-row { display: flex; gap: 14px; align-items: flex-end; flex-wrap: wrap; }
        .field { display: flex; flex-direction: column; gap: 6px; min-width: 180px; }
        .field label { font-size: 13px; font-weight: 600; color: var(--text-main); }
        input[type="text"], input[type="number"], textarea {
            width: 100%;
            padding: 9px 12px;
            border: 1px solid var(--border);
            border-radius: 7px;
            font-size: 14px;
            font-family: inherit;
            color: var(--text-main);
            background: #fff;
        }
        input:focus, textarea:focus {
            outline: none;
            border-color: var(--primary);
            box-shadow: 0 0 0 3px rgba(15, 76, 129, 0.12);
        }
        button {
            padding: 10px 18px;
            background: var(--primary);
            color: #fff;
            border: none;
            border-radius: 7px;
            cursor: pointer;
            font-size: 14px;
            font-weight: 600;
        }
        button:hover { background: var(--primary-hover); }
        .alert-error { background: #fef2f2; color: #991b1b; border: 1px solid #fecaca; padding: 12px 16px; border-radius: 8px; margin-bottom: 16px; }
        .alert-warn { background: #fffbeb; color: #92400e; border: 1px solid #fde68a; padding: 12px 16px; border-radius: 8px; margin-bottom: 16px; }
        .alert-ok { background: #f0fdf4; color: #166534; border: 1px solid #bbf7d0; padding: 12px 16px; border-radius: 8px; margin-bottom: 16px; }
        .triaje-box {
            background: #eff6ff;
            border: 1px solid #bfdbfe;
            border-left: 4px solid var(--primary);
            padding: 16px;
            border-radius: 8px;
            margin-bottom: 18px;
        }
        .badge-prio {
            background: #dc2626;
            color: #fff;
            padding: 3px 9px;
            border-radius: 999px;
            font-size: 12px;
            font-weight: 700;
            margin-left: 6px;
        }
        .paciente-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(210px, 1fr));
            gap: 12px;
            font-size: 14px;
        }
        .dato-item { background: #f8fafc; padding: 10px 12px; border-radius: 7px; border: 1px solid #e2e8f0; }
        .dato-item span { display: block; font-size: 12px; color: var(--text-muted); margin-bottom: 2px; }
        table { width: 100%; border-collapse: collapse; margin-top: 8px; }
        th, td { border: 1px solid #e2e8f0; padding: 10px 12px; text-align: left; font-size: 14px; }
        th { background: #f1f5f9; color: var(--text-main); font-weight: 600; }
    </style>
</head>
<body>
<div class="container">

    <div class="page-header">
        <div>
            <h1>Consulta de Medicina General (CUS08)</h1>
            <p>Búsqueda clínica por Orden de Atención, revisión de triaje y registro médico</p>
        </div>
        <a href="<%= request.getContextPath() %>/menu.jsp" class="btn-back">&larr; Regresar</a>
    </div>

    <% if (errorMsg != null) { %>
        <div class="alert-error"><%= errorMsg %></div>
    <% } %>

    <% if (exitoMsg != null) { %>
        <div class="alert-ok"><%= exitoMsg %></div>
    <% } %>

    <div class="card">
        <h3>Buscar Orden de Atención</h3>
        <form action="<%= request.getContextPath() %>/AtencionServlet" method="post">
            <input type="hidden" name="accion" value="cargar">
            <div class="form-row">
                <div class="field">
                    <label for="idOrdenAtencion">ID Orden de Atención *</label>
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
                <div class="dato-item"><span>DNI</span><strong><%= paciente.getDni() %></strong></div>
                <div class="dato-item"><span>Nombres y Apellidos</span><strong><%= paciente.getNombres() %> <%= paciente.getApellidos() %></strong></div>
                <div class="dato-item"><span>Sexo</span><strong><%= paciente.getSexo() != null ? paciente.getSexo() : "-" %></strong></div>
                <div class="dato-item"><span>Fecha de Nacimiento</span><strong><%= paciente.getFechaNacimiento() != null ? paciente.getFechaNacimiento() : "-" %></strong></div>
                <div class="dato-item"><span>Teléfono</span><strong><%= paciente.getTelefono() != null ? paciente.getTelefono() : "-" %></strong></div>
                <div class="dato-item"><span>Condición</span><strong><%= paciente.getCondicion() != null ? paciente.getCondicion() : "-" %></strong></div>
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
                Talla: <%= triaje.getTalla() %> m
                <span class="badge-prio">Prioridad <%= triaje.getPrioridad() %></span>
            </div>
            <div style="margin-top: 8px;">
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
                <p style="color: var(--text-muted); margin: 0;">No hay registros previos en la historia clínica para este paciente.</p>
            <% } %>
        </div>

        <div class="card">
            <h3>Registro de Atención Médica</h3>
            <form action="<%= request.getContextPath() %>/AtencionServlet" method="post">
                <input type="hidden" name="accion" value="guardar">
                <input type="hidden" name="idOrdenAtencion" value="<%= idOrdenBuscada %>">
                <input type="hidden" name="dni" value="<%= paciente.getDni() %>">

                <div class="form-row" style="margin-bottom: 14px;">
                    <div class="field" style="flex: 1;">
                        <label for="motivoConsulta">Motivo de Consulta *</label>
                        <input type="text" id="motivoConsulta" name="motivoConsulta" required>
                    </div>
                    <div class="field">
                        <label for="cie10">Código Diagnóstico CIE-10 *</label>
                        <input type="text" id="cie10" name="cie10" required placeholder="Ej. J00">
                    </div>
                </div>

                <div class="field" style="margin-bottom: 14px;">
                    <label for="tratamiento">Tratamiento *</label>
                    <textarea id="tratamiento" name="tratamiento" rows="2" required></textarea>
                </div>

                <div class="field" style="margin-bottom: 16px;">
                    <label for="observaciones">Observaciones</label>
                    <textarea id="observaciones" name="observaciones" rows="2"></textarea>
                </div>

                <button type="submit">Guardar Atención</button>
            </form>
        </div>
    <% } %>

</div>
</body>
</html>