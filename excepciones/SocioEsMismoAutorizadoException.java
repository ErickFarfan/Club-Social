package club.excepciones;

/**
 * Excepcion lanzada cuando un socio intenta agregarse a si mismo como autorizado.
 */
public class SocioEsMismoAutorizadoException extends Exception {

    public SocioEsMismoAutorizadoException() {
        super("El socio no puede agregarse a si mismo como autorizado.");
    }
}
