package mx.taller.cuentas_api.repository;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.model.Cuenta;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager entityManager;

    @Autowired
    CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager entityManager) {
        this.cuentaRepository = cuentaRepository;
        this.entityManager = entityManager;
    }

    @Test
    void guardarId() {
        Cuenta cuenta = cuentaRepository.save(cuentaNueva());

        assertNotNull(cuenta.getId());
    }

    @Test
    void buscarPorId() {
        Cuenta guardada = cuentaRepository.save(cuentaNueva());
        Long id = guardada.getId();
        entityManager.flush();
        entityManager.clear();

        Cuenta encontrada = cuentaRepository.findById(id).orElseThrow();

        assertAll(
                () -> assertEquals("1000000001", encontrada.getNumero()),
                () -> assertEquals("Ana Lopez", encontrada.getNombre()),
                () -> assertEquals(0, new BigDecimal("125.50").compareTo(encontrada.getSaldo())),
                () -> assertEquals(EstatusCuenta.ACTIVA, encontrada.getEstatus()));
    }

    @Test
    void buscarPorCampoDerivado() {
        cuentaRepository.save(cuentaNueva());
        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository.findByNumero("1000000001").isPresent());
        assertTrue(cuentaRepository.findByNumero("9999999999").isEmpty());
    }

    @Test
    void eliminar() {
        Cuenta guardada = cuentaRepository.save(cuentaNueva());
        Long id = guardada.getId();
        entityManager.flush();
        entityManager.clear();

        cuentaRepository.deleteById(id);
        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository.findById(id).isEmpty());
    }

    private Cuenta cuentaNueva() {
        return new Cuenta("1000000001", "Ana Lopez", new BigDecimal("125.50"));
    }
}