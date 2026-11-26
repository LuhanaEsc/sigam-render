package pe.edu.usil.sigam.util;
import java.util.regex.Matcher; 
import java.util.regex.Pattern; 

/** Lectura mínima de campos de texto en las respuestas JSON de RENIEC y SIS (RNF15). */ 
public final class JsonUtil { 
    private JsonUtil() { } 
    public static String campo(String json, String nombre) { 
        Matcher m = Pattern.compile("\"" + nombre + "\"\\s*:\\s*\"([^\"]*)\"").matcher(json); 
        return m.find() ? m.group(1) : null; 
    } 
} 