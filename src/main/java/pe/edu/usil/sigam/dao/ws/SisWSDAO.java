package pe.edu.usil.sigam.dao.ws;
import java.net.URI; 
import java.net.http.HttpClient; 
import java.net.http.HttpRequest; 
import java.net.http.HttpResponse; 
import java.time.Duration; 
import pe.edu.usil.sigam.dao.SisDAO; 
import pe.edu.usil.sigam.util.JsonUtil; 

/** Consulta el servicio REST del SIS. Devuelve "Pendiente" si no responde (ESC03-02). */ 
public class SisWSDAO implements SisDAO { 
    private static final String URL = 
        System.getenv().getOrDefault("SIGAM_SIS_URL", "https://ws.sis.gob.pe/api/afiliacion/"); 
    private final HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build(); 

    @Override 
    public String consultarAfiliacion(String dni) { 
        try { 
            HttpRequest req = HttpRequest.newBuilder(URI.create(URL + dni)) 
                .timeout(Duration.ofSeconds(5)).header("Accept", "application/json").GET().build(); 
            HttpResponse<String> resp = cliente.send(req, HttpResponse.BodyHandlers.ofString()); 
            if (resp.statusCode() != 200) return "Pendiente"; 
            String estado = JsonUtil.campo(resp.body(), "estado"); 
            return "ACTIVO".equalsIgnoreCase(estado) ? "Vigente" : "No vigente"; 
        } catch (Exception e) { 
            return "Pendiente"; 
        } 
    } 
} 