package mx.taller.cuentas_api.util;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;

public class MontoUtilTest {

    @Test
    void montoPositivoNoLanzaExcepcion() {
        assertDoesNotThrow(() -> MontoUtil.validarPositivo(new BigDecimal("0.01")));
    }

    @Test
    void ceroNegativoONuloLanzaMontoInvalidoException() {
        assertAll(
                () -> assertThrows(MontoInvalidoException.class,
                        () -> MontoUtil.validarPositivo(BigDecimal.ZERO)),
                () -> assertThrows(MontoInvalidoException.class,
                        () -> MontoUtil.validarPositivo(new BigDecimal("-1"))),
                () -> assertThrows(MontoInvalidoException.class,
                        () -> MontoUtil.validarPositivo(null)));
    }

    @Test
    void montoInvalidoEsDatoInvalido() {
        assertInstanceOf(DatoInvalidoException.class,
                new MontoInvalidoException("El monto debe ser mayor que cero"));
    }
}
