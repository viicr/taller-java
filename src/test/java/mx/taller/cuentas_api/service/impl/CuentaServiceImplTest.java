package mx.taller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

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
import mx.taller.cuentas_api.exception.CuentaConSaldoException;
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
            cuentaService.abrir("Victoria", new BigDecimal("100.00"));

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
        Cuenta primera = new Cuenta("1000000001", "Victoria", new BigDecimal("100.00"));
        Cuenta segunda = new Cuenta("1000000002", "Victoria", BigDecimal.ZERO);
        when(cuentaRepository.findAll()).thenReturn(List.of(primera, segunda));

        List<Cuenta> resultado = cuentaService.listar();

        assertEquals(2, resultado.size());
        verify(cuentaRepository).findAll();
    }

    @Test
    @DisplayName("P5 (R5): actualizar una cuenta inexistente no guarda")
    void actualizarTitularCuentaInexistenteLanzaExcepcionSinGuardar() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.actualizarTitular(99L, "Ana María López"));
        verify(cuentaRepository, never()).save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P6: actualizar el titular de una cuenta existente la guarda")
    void actualizarTitularCuentaExistenteLaActualizaYGuarda() {
        Cuenta cuenta = new Cuenta("1000000001", "Victoria", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaRepository.save(cuenta)).thenReturn(cuenta);

        Cuenta resultado = cuentaService.actualizarTitular(1L, "Ana María López");

        assertEquals("Ana María López", resultado.getNombre());
        verify(cuentaRepository).save(cuenta);
    }

    @Test
    @DisplayName("P7 (R5): cerrar una cuenta inexistente no la elimina")
    void cerrarCuentaInexistenteLanzaExcepcionSinEliminar() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.cerrar(99L));
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P8: cerrar una cuenta con saldo cero la elimina")
    void cerrarCuentaSinSaldoLaElimina() {
        Cuenta cuenta = new Cuenta("1000000002", "Victoria", BigDecimal.ZERO);
        cuenta.setId(2L);
        when(cuentaRepository.findById(2L)).thenReturn(Optional.of(cuenta));

        cuentaService.cerrar(2L);

        verify(cuentaRepository).deleteById(2L);
    }

    @Test
    @DisplayName("P9 (R6): no se puede cerrar una cuenta con saldo")
    void cerrarCuentaConSaldoLanzaExcepcionSinEliminar() {
        Cuenta cuenta = new Cuenta("1000000003", "Ana", new BigDecimal("100.00"));
        cuenta.setId(3L);
        when(cuentaRepository.findById(3L)).thenReturn(Optional.of(cuenta));

        assertThrows(CuentaConSaldoException.class,
                () -> cuentaService.cerrar(3L));
        verify(cuentaRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("P10: propaga los errores del repositorio al eliminar")
    void cerrarPropagaErrorDelRepositorio() {
        Cuenta cuenta = new Cuenta("1000000004", "Victoria", BigDecimal.ZERO);
        cuenta.setId(4L);
        when(cuentaRepository.findById(4L)).thenReturn(Optional.of(cuenta));
        IllegalStateException falloRepositorio = new IllegalStateException("Fallo al borrar");
        doThrow(falloRepositorio).when(cuentaRepository).deleteById(4L);

        IllegalStateException resultado = assertThrows(IllegalStateException.class,
                () -> cuentaService.cerrar(4L));

        assertSame(falloRepositorio, resultado);
    }


}
