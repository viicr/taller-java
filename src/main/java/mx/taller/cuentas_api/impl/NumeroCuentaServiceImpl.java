package mx.taller.cuentas_api.impl;

import mx.taller.cuentas_api.service.NumeroCuentaService;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class NumeroCuentaServiceImpl implements NumeroCuentaService {
    private final AtomicLong contador = new AtomicLong(1_000_000_000L);

    public String siguiente(){
        return Long.toString(contador.getAndIncrement());
    }
}
