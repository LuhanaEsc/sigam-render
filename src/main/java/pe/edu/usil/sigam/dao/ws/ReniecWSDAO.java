package pe.edu.usil.sigam.dao.ws;
import java.net.URI; 
import java.net.http.HttpClient; 
import java.net.http.HttpRequest; 
import java.net.http.HttpResponse; 
import java.time.Duration; 
import java.time.LocalDate; 
import pe.edu.usil.sigam.bean.BeanPaciente; 
import pe.edu.usil.sigam.dao.ReniecDAO; 
import pe.edu.usil.sigam.util.JsonUtil; 

/** Consulta el servicio REST de RENIEC (RNF15). Devuelve null si no hay respuesta (ESC02-2). */ 
public class ReniecWSDAO implements ReniecDAO { 
    private static final String URL = 
        System.getenv().getOrDefault("SIGAM_RENIEC_URL", "https://ws.reniec.gob.pe/api/dni/"); 
    private final HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build(); 

    @Override 
    public BeanPaciente consultarIdentidad(String dni) { 
        try { 
            HttpRequest req = HttpRequest.newBuilder(URI.create(URL + dni)) 
                .timeout(Duration.ofSeconds(5)).header("Accept", "application/json").GET().build(); 
            HttpResponse<String> resp = cliente.send(req, HttpResponse.BodyHandlers.ofString()); 
            if (resp.statusCode() != 200) return null; 
            String json = resp.body(); 
            BeanPaciente p = new BeanPaciente(); 
            p.setDni(dni); 
            p.setNombres(JsonUtil.campo(json, "nombres")); 
            p.setApellidos(JsonUtil.campo(json, "apellidos")); 
            String fn = JsonUtil.campo(json, "fechaNacimiento"); 
            p.setFechaNacimiento(fn == null ? null : LocalDate.parse(fn)); 
            p.setEstadoValidacion("Validado"); 
            return p; 
        } catch (Exception e) { 
            return null;   // DNI no encontrado o servicio no disponible 
        } 
    } 
} 