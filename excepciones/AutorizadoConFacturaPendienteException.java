package club.excepciones;

/**
 * Excepcion lanzada cuando se intenta eliminar un autorizado que tiene facturas sin pagar.
 */
public class AutorizadoConFacturaPendienteException extends Exception {

    public AutorizadoConFacturaPendienteException(String nombre) {
        super("No se puede eliminar a '" + nombre + "' porque tiene una factura pendiente de pago.");
    }
}
