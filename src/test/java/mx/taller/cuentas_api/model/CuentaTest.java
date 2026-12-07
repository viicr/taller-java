package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
//importar DatoInvalidoException
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;


public class CuentaTest {
    private Cuenta cuenta;

    @BeforeEach
    public void preparar() {
        cuenta = new Cuenta("1000000000", "Victoria");
    }

    @Test
    @DisplayName("Ciclo 1: guarda el número de cuenta, titular y saldo inicial y su ID es null")
    public void crearCreada() {
        //Guarda número de cuenta, titular y saldo inicial para futuras verificaciones
        String numero = cuenta.getNumero();
        String nombre = cuenta.getNombre();
        BigDecimal saldo = cuenta.getSaldo();   


        org.junit.jupiter.api.Assertions.assertAll(
                () -> assertEquals("1000000000", numero),
                () -> assertEquals("Victoria", nombre),
                () -> assertEquals(0, saldo.compareTo(BigDecimal.ZERO))
        );
    }

    @Test //Este test verifica que se pueda cargar un no nulo o vacio
    @DisplayName("Ciclo 2: cargar monto positivo")
    public void TitularNulo() {
        assertAll(
            () -> assertThrows(
                    DatoInvalidoException.class,
                    () -> new Cuenta("1000000001", "  ")),
            () -> assertThrows(
                    DatoInvalidoException.class,
                    () -> new Cuenta("1000000002", null))
        );
    }

    @Test
    @DisplayName("Ciclo 3: saldo inicial negativo")
    public void saldoInicialNegativoEsInvalido() {
        assertThrows(
                MontoInvalidoException.class,
                () -> new Cuenta("1000000003", "Victoria", new BigDecimal("-0.01")));
    }

    @Test
    @DisplayName("Ciclo 8 R3: saldo insuficiente")
    public void cargarMasQueElSaldoEsInsuficiente() {
        assertThrows(
                SaldoInsuficienteException.class,
                () -> cuenta.cargar(new BigDecimal("100.1")));

        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("0.00")));
    }


}



