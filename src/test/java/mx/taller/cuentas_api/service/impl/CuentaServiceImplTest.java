package mx.taller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.exception.CuentaNoEncontradaException;
import mx.taller.cuentas_api.repository.CuentaRepository;
import mx.taller.cuentas_api.service.NumeroCuentaService;

/**
 * Material base del módulo 6: esqueleto vacío. Aquí van las anotaciones de
 * Mockito, los dobles de prueba y cada prueba, una a la vez y antes de su código.
 */

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock 
    private CuentaRepository cuentaRepository;

    @Mock 
    private NumeroCuentaService numeroCuentaService;

    @InjectMocks 
    private CuentaServiceImpl cuentaService;

    @Test 
    @DisplayName ("P1. Abrir y guardar la cuenta")
    public void abrirCuentaYGuardarTest(){
        when(numeroCuentaService.siguiente()).thenReturn("10000000");
        when(cuentaRepository.save(any(Cuenta.class)))
        .thenAnswer((invocation)->{
            Cuenta c = invocation.getArgument(0);
            c.setId(1L);
            return c;
        });

        Cuenta cuenta = 
            cuentaService.abrir("Hugo", new BigDecimal("100.00"));

            //assert
            assertAll(
                () -> assertEquals(1L, cuenta.getId()),
                () -> assertEquals("10000000", cuenta.getNumero())

            );

            verify(numeroCuentaService, times(1)).siguiente();
            verify(cuentaRepository).save(any(Cuenta.class));
    }

     //TEST 2
    @Test
    @DisplayName("P2: consultar debe devolver la cuenta encontrada por id")
    void consultarDevuelveCuentaExistente() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);

        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        Cuenta resultado = cuentaService.consultar(1L);

        assertSame(cuenta, resultado);
    }

    @Test
    @DisplayName("P3 (R5): consultar una cuenta inexistente lanza CuentaNoEncontradaException")
    void consultarCuentaInexistenteLanzaExcepcion() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.consultar(99L));
    }

    @Test
    @DisplayName("P4: listar devuelve las cuentas del repositorio")
    void listarDevuelveLasCuentasDelRepositorio() {
        Cuenta primera = new Cuenta("1000000001", "Ana", new BigDecimal("100.00"));
        Cuenta segunda = new Cuenta("1000000002", "Luis", BigDecimal.ZERO);
        when(cuentaRepository.findAll()).thenReturn(List.of(primera, segunda));

        List<Cuenta> resultado = cuentaService.listar();

        assertEquals(2, resultado.size());
        verify(cuentaRepository).findAll();
    }


}
