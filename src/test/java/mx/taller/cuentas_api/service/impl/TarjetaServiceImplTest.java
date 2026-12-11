package mx.taller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.model.Tarjeta;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas_api.repository.TarjetaRepository;

@ExtendWith(MockitoExtension.class)
class TarjetaServiceImplTest {

    @Mock
    private TarjetaRepository tarjetaRepository;

    @InjectMocks
    private TarjetaServiceImpl tarjetaService;

    @Test
    @DisplayName("Ciclo 1: crear una tarjeta guarda número, tipo y límite y devuelve el id generado")
    void crearTarjetaCorrectamente() {
        when(tarjetaRepository.save(any(Tarjeta.class))).thenAnswer(invocation -> {
            Tarjeta tarjeta = invocation.getArgument(0);
            tarjeta.setId(1L);
            return tarjeta;
        });

        Tarjeta resultado = tarjetaService.crear(
                "4000123412341234", "CREDITO", new BigDecimal("1000.00"));

        assertAll(
                () -> assertEquals(1L, resultado.getId()),
                () -> assertEquals("4000123412341234", resultado.getNumero()),
                () -> assertEquals("CREDITO", resultado.getTipo()),
                () -> assertEquals(new BigDecimal("1000.00"), resultado.getLimite()));
        verify(tarjetaRepository).save(any(Tarjeta.class));
    }

    @Test
    @DisplayName("Ciclo 2: crear una tarjeta con límite cero es inválido y no consulta el repositorio")
    void crearTarjetaConLimiteCeroEsInvalido() {
        assertThrows(DatoInvalidoException.class,
                () -> tarjetaService.crear("4000123412341234", "CREDITO", BigDecimal.ZERO));

        verifyNoInteractions(tarjetaRepository);
    }

    @Test
    @DisplayName("Ciclo 3: buscar por id devuelve la tarjeta encontrada en el repositorio")
    void buscarPorIdDevuelveTarjetaExistente() {
        Tarjeta tarjeta = new Tarjeta("4000123412341234", "CREDITO", new BigDecimal("1000.00"));
        tarjeta.setId(1L);
        when(tarjetaRepository.findById(1L)).thenReturn(Optional.of(tarjeta));

        Tarjeta resultado = tarjetaService.buscarPorId(1L);

        assertSame(tarjeta, resultado);
        verify(tarjetaRepository).findById(1L);
    }

    @Test
    @DisplayName("Ciclo 4: buscar una tarjeta inexistente lanza TarjetaNoEncontradaException")
    void buscarPorIdInexistenteLanzaExcepcion() {
        when(tarjetaRepository.findById(99L)).thenReturn(Optional.empty());

        TarjetaNoEncontradaException excepcion = assertThrows(TarjetaNoEncontradaException.class,
                () -> tarjetaService.buscarPorId(99L));

        assertEquals("No existe la tarjeta con id 99", excepcion.getMessage());
        verify(tarjetaRepository).findById(99L);
    }

}