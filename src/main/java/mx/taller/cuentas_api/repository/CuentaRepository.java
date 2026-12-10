package mx.taller.cuentas_api.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.taller.cuentas_api.model.Cuenta;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    Optional<Cuenta> findByNumero(String numero);

    List<Cuenta> findByNombreContainingIgnoreCase(String nombre);
}