package club.excepciones;

/**
 * Excepcion lanzada cuando el socio no tiene fondos suficientes para una operacion.
 */
public class FondosInsuficientesException extends Exception {

    public FondosInsuficientesException(double fondosActuales, double montoRequerido) {
        super("Fondos insuficientes. Fondos disponibles: $" + fondosActuales
                + ". Monto requerido: $" + montoRequerido);
    }
}
