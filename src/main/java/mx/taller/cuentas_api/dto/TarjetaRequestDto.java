package mx.taller.cuentas_api.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TarjetaRequestDto {

    private String numero;
    private String tipo;
    private BigDecimal limite;
}