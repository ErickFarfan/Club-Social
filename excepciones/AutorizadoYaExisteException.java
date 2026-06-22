package club.excepciones;

/**
 * Excepcion lanzada cuando se intenta agregar un autorizado que ya existe.
 */
public class AutorizadoYaExisteException extends Exception {

    public AutorizadoYaExisteException(String nombre) {
        super("El autorizado '" + nombre + "' ya se encuentra registrado para este socio.");
    }
}
