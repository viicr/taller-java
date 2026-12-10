package mx.taller.cuentas_api.util;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MontoUtilTest {

    @Test
    @DisplayName("Un monto positivo no lanza excepcion")
    void validarPositivoConMontoPositivoNoLanzaExcepcion() {
        assertDoesNotThrow(() -> MontoUtil.validarPositivo(new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Cero, negativo y nulo lanzan MontoInvalidoException")
    void validarPositivoConCeroNegativoONuloLanzaExcepcion() {
        assertAll(
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(BigDecimal.ZERO)
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(new BigDecimal("-1"))
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(null)
            )
        );
    }

    @Test
    @DisplayName("MontoInvalidoException es un DatoInvalidoException")
    void montoInvalidoExceptionEsDatoInvalidoException() {
        MontoInvalidoException ex = assertThrows(
            MontoInvalidoException.class,
            () -> MontoUtil.validarPositivo(BigDecimal.ZERO)
        );
        assertTrue(ex instanceof DatoInvalidoException);
        assertInstanceOf(DatoInvalidoException.class, ex);
    }
}
