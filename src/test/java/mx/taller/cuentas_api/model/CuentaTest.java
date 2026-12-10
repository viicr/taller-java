package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.enums.EstatusCuenta;

public class CuentaTest {

    private Cuenta cuenta;

    @BeforeEach
    public void preparar() {
        cuenta = new Cuenta("1000000000", "Victoria", new BigDecimal("100.00"));
    }

    @Test
    @DisplayName("Ciclo 1: guarda número, titular y saldo inicial, y su ID es null")
    public void crearCuenta() {
        assertAll(
                () -> assertEquals("1000000000", cuenta.getNumero()),
                () -> assertEquals("Victoria", cuenta.getNombre()),
                () -> assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo())),
                () -> assertNull(cuenta.getId()));
    }

    @Test
    @DisplayName("Ciclo 9: toda cuenta nueva nace activa")
    public void cuentaNuevaNaceActiva() {
        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }

    @Test
    @DisplayName("Ciclo 10: bloquear deja la cuenta bloqueada")
    public void bloquearDejaLaCuentaBloqueada() {
        cuenta.bloquear();

        assertEquals(EstatusCuenta.BLOQUEADA, cuenta.getEstatus());
    }

    @Test
    @DisplayName("Ciclo 11: desbloquear devuelve la cuenta a activa")
    public void desbloquearDevuelveLaCuentaAActiva() {
        cuenta.bloquear();

        cuenta.desbloquear();

        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }

    @Test
    @DisplayName("Ciclo 12: una cuenta bloqueada no acepta abonos y conserva el saldo")
    public void cuentaBloqueadaNoAceptaAbonos() {
        cuenta.bloquear();

        assertThrows(CuentaBloqueadaException.class,
                () -> cuenta.abonar(new BigDecimal("25.00")));

        assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()));
    }

    @Test
    @DisplayName("Ciclo 13: una cuenta bloqueada no acepta cargos y conserva el saldo")
    public void cuentaBloqueadaNoAceptaCargos() {
        cuenta.bloquear();

        assertThrows(CuentaBloqueadaException.class,
                () -> cuenta.cargar(new BigDecimal("25.00")));

        assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()));
    }

    @Test
    @DisplayName("Ciclo 14: actualizarTitular cambia el titular")
    public void actualizarTitularCambiaElTitular() {
        cuenta.actualizarTitular("Ana María López");

        assertEquals("Ana María López", cuenta.getNombre());
    }

    @Test
    @DisplayName("Ciclo 15 (R1): titular vacío o nulo es inválido y no cambia")
    public void actualizarTitularVacioONuloEsInvalido() {
        assertAll(
                () -> assertThrows(DatoInvalidoException.class,
                        () -> cuenta.actualizarTitular("  ")),
                () -> assertThrows(DatoInvalidoException.class,
                        () -> cuenta.actualizarTitular(null)));

        assertEquals("Victoria", cuenta.getNombre());
    }

    @Test
    @DisplayName("Ciclo 2 (R1): el titular vacío o nulo es un dato inválido")
    public void titularVacioONuloEsInvalido() {
        assertAll(
                () -> assertThrows(DatoInvalidoException.class,
                        () -> new Cuenta("1000000001", "  ", BigDecimal.ZERO)),
                () -> assertThrows(DatoInvalidoException.class,
                        () -> new Cuenta("1000000002", null, BigDecimal.ZERO)));
    }

    @Test
    @DisplayName("Ciclo 3 (R1): el saldo inicial negativo es un monto inválido")
    public void saldoInicialNegativoEsInvalido() {
        assertThrows(MontoInvalidoException.class,
                () -> new Cuenta("1000000003", "Victoria", new BigDecimal("-0.01")));
    }

    @Test
    @DisplayName("Ciclo 4: abonar suma el monto al saldo")
    public void abonarSumaAlSaldo() {
        cuenta.abonar(new BigDecimal("50.00"));

        assertEquals(0, new BigDecimal("150.00").compareTo(cuenta.getSaldo()));
    }

    @Test
    @DisplayName("Ciclo 5 (R2): abonar cero o un monto negativo es inválido")
    public void abonarMontoNoPositivoEsInvalido() {
        assertAll(
                () -> assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(BigDecimal.ZERO)),
                () -> assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(new BigDecimal("-5"))));

        assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()));
    }

    @Test
    @DisplayName("Ciclo 6: cargar resta el monto del saldo")
    public void cargarRestaDelSaldo() {
        cuenta.cargar(new BigDecimal("30.00"));

        assertEquals(0, new BigDecimal("70.00").compareTo(cuenta.getSaldo()));
    }

    @Test
    @DisplayName("Ciclo 7 (R2): cargar cero o un monto negativo es inválido")
    public void cargarMontoNoPositivoEsInvalido() {
        assertAll(
                () -> assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(BigDecimal.ZERO)),
                () -> assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(new BigDecimal("-5"))));

        assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()));
    }

    @Test
    @DisplayName("Ciclo 8 (R3): cargar más que el saldo lanza saldo insuficiente y no lo cambia")
    public void cargarMasQueElSaldoEsInsuficiente() {
        assertThrows(SaldoInsuficienteException.class,
                () -> cuenta.cargar(new BigDecimal("100.01")));

        assertEquals(0, new BigDecimal("100.00").compareTo(cuenta.getSaldo()));
    }
}


