package mx.taller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class NumeroCuentaServiceImplTest {

    private NumeroCuentaServiceImpl servicio;

    @BeforeEach
    void setUp() {
        servicio = new NumeroCuentaServiceImpl();
    }

    @Test
    void NumeroCuentaDiezDigitos() {
        String numero = servicio.siguiente();

        assertTrue(numero.matches("\\d{10}"));
    }

    @Test
    void NumeroDistintosConsecutivo() {
        String primero = servicio.siguiente();
        String segundo = servicio.siguiente();

        assertNotEquals(primero, segundo);
        assertEquals(Long.parseLong(primero) + 1, Long.parseLong(segundo));
    }
}