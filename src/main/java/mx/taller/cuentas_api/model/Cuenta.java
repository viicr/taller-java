package mx.taller.cuentas_api.model;


import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.util.MontoUtil;



@Getter
public class Cuenta {
    @Setter




    private Long id;
    private String numero;
    private String nombre;
    private BigDecimal saldo;
    private EstatusCuenta estatus = EstatusCuenta.ACTIVA;




    //Ciclo 1: crea una cuenta con número, titular y saldo inicial en cero
    public Cuenta(String numero, String nombre) {
        this(numero, nombre, BigDecimal.ZERO);
    }

    public Cuenta(String numero, String nombre, BigDecimal saldoInicial) {
        this.numero = numero;
        validarTitular(nombre);
        this.nombre = nombre;
        if (saldoInicial.signum() < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }
        this.saldo = saldoInicial;
    }




    //Ciclo 8 R3: saldo insuficiente
    public void cargar(BigDecimal monto) {
        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta está bloqueada");
        }
        MontoUtil.validarPositivo(monto);
        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("El saldo es insuficiente");
        }
        saldo = saldo.subtract(monto);
    }


    //Crear titular si es null o vacío 
    public void crearTitular(String nombre) {
        validarTitular(nombre);
        this.nombre = nombre;
    }

    private void validarTitular(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("El titular no puede ser vacío o nulo");
        }
    }

    public void actualizarTitular(String titular) {
        validarTitular(titular);
        this.nombre = titular;
    }

    public void abonar(BigDecimal monto) {
        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta está bloqueada");
        }
        MontoUtil.validarPositivo(monto);
        saldo = saldo.add(monto);
    }

    public void bloquear() {
        estatus = EstatusCuenta.BLOQUEADA;
    }

    public void desbloquear() {
        estatus = EstatusCuenta.ACTIVA;
    }

    public void setId(Long id) {
        this.id = id;
    }

}