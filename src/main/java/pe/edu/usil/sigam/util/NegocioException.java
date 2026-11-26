package pe.edu.usil.sigam.util;

/** Error de regla de negocio (mensaje apto para mostrar al usuario). */
public class NegocioException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public NegocioException(String mensaje) {
        super(mensaje);
    }
}