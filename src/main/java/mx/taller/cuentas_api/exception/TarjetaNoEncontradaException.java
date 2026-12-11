package mx.taller.cuentas_api.exception;

public class TarjetaNoEncontradaException extends RecursoNoEncontradoException {

    public TarjetaNoEncontradaException(Long id) {
        super("No existe la tarjeta con id " + id);
    }
}