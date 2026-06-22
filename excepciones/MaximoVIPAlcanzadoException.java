package club.excepciones;

/**
 * Excepcion lanzada cuando el club ya tiene el maximo de socios VIP permitidos.
 */
public class MaximoVIPAlcanzadoException extends Exception {

    public MaximoVIPAlcanzadoException() {
        super("El club no acepta mas socios VIP. Se ha alcanzado el limite de 3.");
    }
}
