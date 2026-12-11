package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tarjetas")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero")
    private String numero;

    @Column(name = "tipo")
    private String tipo;

    @Column(name = "limite", precision = 15, scale = 2)
    private BigDecimal limite;

    public Tarjeta(String numero, String tipo, BigDecimal limite) {
        this.numero = numero;
        this.tipo = tipo;
        this.limite = limite;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void actualizar(String tipo, BigDecimal limite) {
        this.tipo = tipo;
        this.limite = limite;
    }
}