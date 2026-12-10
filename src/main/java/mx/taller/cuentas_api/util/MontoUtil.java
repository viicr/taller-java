package mx.taller.cuentas_api.util;

import java.math.BigDecimal;

import mx.taller.cuentas_api.exception.MontoInvalidoException;

public final class MontoUtil {

    private MontoUtil() {
    }

    public static void validarPositivo(BigDecimal monto) {
        if (monto == null || monto.signum() <= 0) {
            throw new MontoInvalidoException("El monto debe ser mayor que cero");
        }
    }
}
