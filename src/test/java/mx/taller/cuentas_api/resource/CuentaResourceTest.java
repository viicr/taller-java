package mx.taller.cuentas_api.resource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.net.URI;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas_api.dto.CuentaRequestDto;
import mx.taller.cuentas_api.exception.CuentaNoEncontradaException;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.service.CuentaService;


@ExtendWith(MockitoExtension.class)
class CuentaResourceTest {

    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaResource cuentaResource;

    private static Cuenta cuentaGuardada(Long id, String saldo) {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal(saldo));
        cuenta.setId(id);
        return cuenta;
    }

    @Test
    @DisplayName("consultar responde 200 con la cuenta que devuelve el servicio")
    void consultarResponde200ConLaCuenta() {
        Cuenta cuenta = cuentaGuardada(1L, "100.00");
        when(cuentaService.consultar(1L)).thenReturn(cuenta);

        Response response = cuentaResource.consultar(1L);

        assertEquals(200, response.getStatus());
        assertSame(cuenta, response.getEntity());
    }

    @Test
    @DisplayName("consultar una cuenta inexistente deja pasar la excepción (el 404 lo pone el mapper)")
    void consultarInexistenteLanzaLaExcepcion() {
        when(cuentaService.consultar(99L)).thenThrow(new CuentaNoEncontradaException(99L));

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaResource.consultar(99L));
    }

    @Test
    @DisplayName("abrir responde 201 con Location /cuentas/{id} y llama al servicio")
    void abrirResponde201ConLocation() {
        //Arrange
        CuentaRequestDto dto = new CuentaRequestDto();
        dto.setTitular("Ana López");
        dto.setSaldoInicial(new BigDecimal("100.00"));
        when(cuentaService.abrir("Ana López", new BigDecimal("100.00"))).thenReturn(cuentaGuardada(1L, "100.00"));

        //Act
        Response response = cuentaResource.abrir(dto);

        //Assert
        assertEquals(201, response.getStatus());
        assertEquals(URI.create("/cuentas/1"), response.getLocation());
        verify(cuentaService).abrir("Ana López", new BigDecimal("100.00"));
    }

    @Test
    @DisplayName("cerrar cuenta verificada sin saldo")
    void cerrarCuenta() {

        //@Arrange
        //Asi no when(cuentaService.cerrar(3L)).thenReturn();
        doNothing().when(cuentaService).cerrar( 3L);

        //Act
        Response response = cuentaResource.cerrar(3L);

        //Assert
        assertEquals(204, response.getStatus());
        verify(cuentaService).cerrar(3L);
    }

}