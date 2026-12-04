package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;

@Getter

public class Cuenta {
    @Setter

    private Long id;
    private String numero;
    private String nombre;
    private BigDecimal saldo;

    public Cuenta(String numero, String nombre) {
        this.numero = numero;
        this.nombre = nombre;
        this.saldo = BigDecimal.ZERO;
    }

    public void cargar(BigDecimal monto) {
        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("El saldo es insuficiente");
        }
        saldo = saldo.subtract(monto);
    }
}