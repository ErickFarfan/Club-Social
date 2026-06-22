package club.excepciones;

/**
 * Excepcion lanzada cuando no existe un socio con la cedula indicada.
 */
public class SocioNoExisteException extends Exception {

    public SocioNoExisteException(String cedula) {
        super("No existe un socio con la cedula: " + cedula);
    }
}
