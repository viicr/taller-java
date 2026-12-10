package mx.taller.cuentas_api.exception;

/**
 * DatoInvalidoException
 */
public class DatoInvalidoException extends ReglaNegocioException {
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }

}
