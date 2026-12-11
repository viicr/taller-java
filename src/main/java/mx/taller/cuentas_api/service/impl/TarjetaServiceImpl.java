package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas_api.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas_api.model.Tarjeta;
import mx.taller.cuentas_api.repository.TarjetaRepository;
import mx.taller.cuentas_api.service.TarjetaService;
import mx.taller.cuentas_api.util.MontoUtil;

@Service
public class TarjetaServiceImpl implements TarjetaService {

    private final TarjetaRepository tarjetaRepository;

    public TarjetaServiceImpl(TarjetaRepository tarjetaRepository) {
        this.tarjetaRepository = tarjetaRepository;
    }

    @Override
    public Tarjeta crear(String numero, String tipo, BigDecimal limite) {
        MontoUtil.validarPositivo(limite);
        Tarjeta tarjeta = new Tarjeta(numero, tipo, limite);
        return tarjetaRepository.save(tarjeta);
    }

    @Override
    public Tarjeta buscarPorId(Long id) {
        return tarjetaRepository.findById(id)
                .orElseThrow(() -> new TarjetaNoEncontradaException(id));
    }

    @Override
    public List<Tarjeta> listar() {
        return tarjetaRepository.findAll();
    }

    @Override
    public Tarjeta actualizar(Long id, String tipo, BigDecimal limite) {
        Tarjeta tarjeta = buscarPorId(id);
        MontoUtil.validarPositivo(limite);
        tarjeta.actualizar(tipo, limite);
        return tarjetaRepository.save(tarjeta);
    }

    @Override
    public void eliminar(Long id) {
        buscarPorId(id);
        tarjetaRepository.deleteById(id);
    }
}