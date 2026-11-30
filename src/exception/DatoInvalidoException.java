package exception;

/**
 * Excepción propia del sistema: se lanza cuando un dato ingresado
 * (manualmente o desde el archivo CSV) no cumple las reglas de validación.
 */
public class DatoInvalidoException extends Exception {

    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
