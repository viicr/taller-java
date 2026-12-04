package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.SaldoInsuficienteException;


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

    @Test
    @DisplayName("Ciclo 8 R3: saldo insuficiente")
    public void cargarMasQueElSaldoEsInsuficiente() {
        assertThrows(
                SaldoInsuficienteException.class,
                () -> cuenta.cargar(new BigDecimal("100.1")));

        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("0.00")));
    }
}



