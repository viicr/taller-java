package mx.taller.cuentas_api.model;


import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.util.MontoUtil;


@NoArgsConstructor (access = AccessLevel.PROTECTED)
@Entity
@Getter
@Table(name = "cuentas")

public class Cuenta {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero", unique = true)
    private String numero;

    @Column(name = "nombre", length = 100)
    private String nombre;

    @Column(name = "saldo", precision = 15, scale = 2)
    private BigDecimal saldo;

    @Column(name = "estatus")
    @Enumerated(EnumType.STRING)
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