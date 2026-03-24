package pe.edu.upeu.resources;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import pe.edu.upeu.dtos.EscuelaRequest;
import pe.edu.upeu.dtos.EscuelaResponse;
import pe.edu.upeu.services.EscuelaService;
import java.net.URI;
import java.util.List;

@Path("/api/escuelas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Escuelas", description = "Gestión de escuelas")
public class EscuelaResource {

    private final EscuelaService escuelaService;

    public EscuelaResource(EscuelaService escuelaService) {
        this.escuelaService = escuelaService;
    }

    @GET
    @Operation(summary = "Listar todas las escuelas")
    public List<EscuelaResponse> listar() {
        return escuelaService.listar();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Obtener escuela por ID")
    public EscuelaResponse obtenerPorId(@PathParam("id") Integer id) {
        return escuelaService.obtenerPorId(id);
    }

    @GET
    @Path("/buscar")
    @Operation(summary = "Buscar escuelas por nombre")
    public List<EscuelaResponse> buscarPorNombre(@QueryParam("nombre") String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return escuelaService.listar();
        }
        return escuelaService.buscarPorNombre(nombre);
    }

    @POST
    @Operation(summary = "Registrar nueva escuela")
    public Response registrar(@Valid EscuelaRequest request) {
        EscuelaResponse response = escuelaService.registrar(request);
        return Response.created(URI.create("/api/escuelas/" + response.getId()))
                .entity(response)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Actualizar escuela")
    public EscuelaResponse actualizar(@PathParam("id") Integer id,
                                      @Valid EscuelaRequest request) {
        return escuelaService.actualizar(id, request);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Eliminar escuela")
    public Response eliminar(@PathParam("id") Integer id) {
        escuelaService.eliminar(id);
        return Response.noContent().build();
    }
}
