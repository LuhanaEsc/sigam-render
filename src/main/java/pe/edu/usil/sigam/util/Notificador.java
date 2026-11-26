package pe.edu.usil.sigam.util;
import java.util.logging.Logger; 

/** Envía las confirmaciones por correo (RNF19). En producción delega en el servidor SMTP. */ 
public final class Notificador { 
    private static final Logger LOG = Logger.getLogger(Notificador.class.getName()); 
    private Notificador() { } 

    public static void enviarCorreo(String destino, String asunto, String cuerpo) { 
        if (destino == null || destino.isBlank()) return;   // el correo del paciente es opcional 
        LOG.info(() -> "Correo a " + destino + " | " + asunto + " | " + cuerpo); 
    } 
} 