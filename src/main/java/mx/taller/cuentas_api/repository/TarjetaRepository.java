package mx.taller.cuentas_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.taller.cuentas_api.model.Tarjeta;

public interface TarjetaRepository extends JpaRepository<Tarjeta, Long> {

    Optional<Tarjeta> findByNumero(String numero);
}