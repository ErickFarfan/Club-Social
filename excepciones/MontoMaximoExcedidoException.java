package club.excepciones;

/**
 * Excepcion lanzada cuando aumentar fondos superaria el limite maximo del socio.
 */
public class MontoMaximoExcedidoException extends Exception {

    public MontoMaximoExcedidoException(double montoMaximo) {
        super("El monto ingresado excede el limite maximo de fondos permitido: $" + montoMaximo);
    }
}
