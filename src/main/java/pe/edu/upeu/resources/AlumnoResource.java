package pe.edu.upeu.resources;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.services.AlumnoService;
import java.net.URI;
import java.util.List;

@Path("/api/alumnos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Alumnos", description = "Gestión de alumnos")
public class AlumnoResource {

    private final AlumnoService alumnoService;

    public AlumnoResource(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @GET
    @Operation(summary = "Listar todos los alumnos")
    public List<AlumnoResponse> listar() {
        return alumnoService.listar();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Obtener alumno por ID")
    public AlumnoResponse obtenerPorId(@PathParam("id") Integer id) {
        return alumnoService.obtenerPorId(id);
    }

    @GET
    @Path("/escuela/{escuelaId}")
    @Operation(summary = "Listar alumnos por escuela")
    public List<AlumnoResponse> listarPorEscuela(@PathParam("escuelaId") Integer escuelaId) {
        return alumnoService.listarPorEscuela(escuelaId);
    }

    @GET
    @Path("/buscar")
    @Operation(summary = "Buscar alumnos por apellidos")
    public List<AlumnoResponse> buscarPorApellidos(@QueryParam("apellidos") String apellidos) {
        if (apellidos == null || apellidos.isBlank()) {
            return alumnoService.listar();
        }
        return alumnoService.buscarPorApellidos(apellidos);
    }

    @POST
    @Operation(summary = "Registrar nuevo alumno")
    public Response registrar(@Valid AlumnoRequest request) {
        AlumnoResponse response = alumnoService.registrar(request);
        return Response.created(URI.create("/api/alumnos/" + response.getIdAlumno()))
                .entity(response)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Actualizar alumno")
    public AlumnoResponse actualizar(@PathParam("id") Integer id,
                                     @Valid AlumnoRequest request) {
        return alumnoService.actualizar(id, request);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Eliminar alumno")
    public Response eliminar(@PathParam("id") Integer id) {
        alumnoService.eliminar(id);
        return Response.noContent().build();
    }
}
