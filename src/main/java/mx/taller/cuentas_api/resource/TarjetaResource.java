package mx.taller.cuentas_api.resource;

import java.net.URI;
import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.springframework.stereotype.Component;

import mx.taller.cuentas_api.dto.TarjetaRequestDto;
import mx.taller.cuentas_api.model.Tarjeta;
import mx.taller.cuentas_api.service.TarjetaService;

@Component
@Path("/tarjetas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TarjetaResource {

    private final TarjetaService tarjetaService;

    public TarjetaResource(TarjetaService tarjetaService) {
        this.tarjetaService = tarjetaService;
    }

    @GET
    public List<Tarjeta> listar() {
        return tarjetaService.listar();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        return Response.ok(tarjetaService.buscarPorId(id)).build();
    }

    @POST
    public Response crear(TarjetaRequestDto dto) {
        Tarjeta tarjeta = tarjetaService.crear(dto.getNumero(), dto.getTipo(), dto.getLimite());
        return Response.created(URI.create("/tarjetas/" + tarjeta.getId()))
                .entity(tarjeta)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Long id, TarjetaRequestDto dto) {
        return Response.ok(tarjetaService.actualizar(id, dto.getTipo(), dto.getLimite())).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        tarjetaService.eliminar(id);
        return Response.noContent().build();
    }
}