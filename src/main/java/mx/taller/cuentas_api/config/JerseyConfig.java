package mx.taller.cuentas_api.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import mx.taller.cuentas_api.mapper.RecursoNoEncontradoExceptionMapper;
import mx.taller.cuentas_api.mapper.ReglaNegocioExceptionMapper;
import mx.taller.cuentas_api.resource.CuentaResource;
import mx.taller.cuentas_api.resource.TarjetaResource;

@Configuration
public class JerseyConfig {

    /** Jersey solo expone lo que se registra aquí: un recurso o mapper sin su línea no existe. */
    @Bean
    public ResourceConfig resourceConfig() {
        ResourceConfig config = new ResourceConfig();
        config.register(CuentaResource.class);
        config.register(TarjetaResource.class);
        config.register(RecursoNoEncontradoExceptionMapper.class);
        config.register(ReglaNegocioExceptionMapper.class);
        return config;
    }
}