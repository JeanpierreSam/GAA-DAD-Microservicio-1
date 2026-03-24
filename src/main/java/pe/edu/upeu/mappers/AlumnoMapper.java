package pe.edu.upeu.mappers;

import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entities.AlumnoEntity;
import pe.edu.upeu.entities.EscuelaEntity;

@ApplicationScoped
public class AlumnoMapper {

    public AlumnoEntity toEntity(AlumnoRequest request, EscuelaEntity escuela) {
        AlumnoEntity entity = new AlumnoEntity();
        entity.setEscuela(escuela);
        entity.setDni(request.getDni());
        entity.setApellidos(request.getApellidos());
        entity.setNombres(request.getNombres());
        entity.setFechaNac(request.getFechaNac());
        entity.setDireccion(request.getDireccion());
        entity.setTelefono(request.getTelefono());
        entity.setCorreo(request.getCorreo());
        return entity;
    }

    public AlumnoResponse toResponse(AlumnoEntity entity) {
        return new AlumnoResponse(
                entity.getIdAlumno(),
                entity.getEscuela().getId(),
                entity.getEscuela().getNombre(),
                entity.getDni(),
                entity.getApellidos(),
                entity.getNombres(),
                entity.getFechaNac(),
                entity.getDireccion(),
                entity.getTelefono(),
                entity.getCorreo()
        );
    }

    public void updateEntity(AlumnoEntity entity, AlumnoRequest request, EscuelaEntity escuela) {
        entity.setEscuela(escuela);
        entity.setDni(request.getDni());
        entity.setApellidos(request.getApellidos());
        entity.setNombres(request.getNombres());
        entity.setFechaNac(request.getFechaNac());
        entity.setDireccion(request.getDireccion());
        entity.setTelefono(request.getTelefono());
        entity.setCorreo(request.getCorreo());
    }
}
