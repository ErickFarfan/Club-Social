package club.excepciones;

/**
 * Excepcion lanzada cuando se intenta afiliar un socio con cedula duplicada.
 */
public class SocioYaExisteException extends Exception {

    public SocioYaExisteException(String cedula) {
        super("Ya existe un socio con la cedula: " + cedula);
    }
}
