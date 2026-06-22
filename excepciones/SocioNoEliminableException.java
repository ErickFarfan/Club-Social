package club.excepciones;

/**
 * Excepcion lanzada cuando un socio no puede ser eliminado del club.
 */
public class SocioNoEliminableException extends Exception {

    public SocioNoEliminableException(String motivo) {
        super("El socio no puede ser eliminado. Motivo: " + motivo);
    }
}
