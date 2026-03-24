package pe.edu.upeu.mappers;

import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.dtos.EscuelaRequest;
import pe.edu.upeu.dtos.EscuelaResponse;
import pe.edu.upeu.entities.EscuelaEntity;

@ApplicationScoped
public class EscuelaMapper {

    public EscuelaEntity toEntity(EscuelaRequest request) {
        EscuelaEntity entity = new EscuelaEntity();
        entity.setNombre(request.getNombre());
        return entity;
    }

    public EscuelaResponse toResponse(EscuelaEntity entity) {
        return new EscuelaResponse(
                entity.getId(),
                entity.getNombre(),
                entity.getAlumnos() != null ? entity.getAlumnos().size() : 0
        );
    }

    public void updateEntity(EscuelaEntity entity, EscuelaRequest request) {
        entity.setNombre(request.getNombre());
    }
}
