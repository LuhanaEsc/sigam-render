package pe.edu.usil.sigam.util;

/** Error de acceso a datos (SQL, conexión). */
public class DatosException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public DatosException(String mensaje) {
        super(mensaje);
    }

    public DatosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}