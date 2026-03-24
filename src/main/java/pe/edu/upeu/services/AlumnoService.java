package pe.edu.upeu.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entities.AlumnoEntity;
import pe.edu.upeu.entities.EscuelaEntity;
import pe.edu.upeu.errors.AlumnoNotFoundException;
import pe.edu.upeu.errors.EscuelaNotFoundException;
import pe.edu.upeu.mappers.AlumnoMapper;
import pe.edu.upeu.repositories.AlumnoRepository;
import pe.edu.upeu.repositories.EscuelaRepository;
import java.util.List;

@ApplicationScoped
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;
    private final EscuelaRepository escuelaRepository;
    private final AlumnoMapper alumnoMapper;

    public AlumnoService(AlumnoRepository alumnoRepository,
                         EscuelaRepository escuelaRepository,
                         AlumnoMapper alumnoMapper) {
        this.alumnoRepository  = alumnoRepository;
        this.escuelaRepository = escuelaRepository;
        this.alumnoMapper      = alumnoMapper;
    }

    public List<AlumnoResponse> listar() {
        return alumnoRepository.listarTodos()
                .stream()
                .map(alumnoMapper::toResponse)
                .toList();
    }

    public AlumnoResponse obtenerPorId(Integer id) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));
        return alumnoMapper.toResponse(entity);
    }

    public List<AlumnoResponse> listarPorEscuela(Integer escuelaId) {
        return alumnoRepository.buscarPorEscuela(escuelaId)
                .stream()
                .map(alumnoMapper::toResponse)
                .toList();
    }

    public List<AlumnoResponse> buscarPorApellidos(String apellidos) {
        return alumnoRepository.buscarPorApellidos(apellidos)
                .stream()
                .map(alumnoMapper::toResponse)
                .toList();
    }

    @Transactional
    public AlumnoResponse registrar(AlumnoRequest request) {
        if (alumnoRepository.existsByDni(request.getDni()))
            throw new BadRequestException("Ya existe un alumno con el DNI: " + request.getDni());

        if (alumnoRepository.existsByCorreo(request.getCorreo()))
            throw new BadRequestException("Ya existe un alumno con el correo: " + request.getCorreo());

        EscuelaEntity escuela = escuelaRepository.buscarPorId(request.getEscuelaId())
                .orElseThrow(() -> new EscuelaNotFoundException(request.getEscuelaId()));

        AlumnoEntity entity = alumnoMapper.toEntity(request, escuela);
        alumnoRepository.persist(entity);
        return alumnoMapper.toResponse(entity);
    }

    @Transactional
    public AlumnoResponse actualizar(Integer id, AlumnoRequest request) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));

        EscuelaEntity escuela = escuelaRepository.buscarPorId(request.getEscuelaId())
                .orElseThrow(() -> new EscuelaNotFoundException(request.getEscuelaId()));

        alumnoMapper.updateEntity(entity, request, escuela);
        return alumnoMapper.toResponse(entity);
    }

    @Transactional
    public void eliminar(Integer id) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));
        alumnoRepository.delete(entity);
    }
}
