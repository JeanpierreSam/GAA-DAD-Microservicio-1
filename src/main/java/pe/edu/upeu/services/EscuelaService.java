package pe.edu.upeu.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import pe.edu.upeu.dtos.EscuelaRequest;
import pe.edu.upeu.dtos.EscuelaResponse;
import pe.edu.upeu.entities.EscuelaEntity;
import pe.edu.upeu.errors.EscuelaNotFoundException;
import pe.edu.upeu.mappers.EscuelaMapper;
import pe.edu.upeu.repositories.EscuelaRepository;
import java.util.List;

@ApplicationScoped
public class EscuelaService {

    private final EscuelaRepository escuelaRepository;
    private final EscuelaMapper escuelaMapper;

    public EscuelaService(EscuelaRepository escuelaRepository, EscuelaMapper escuelaMapper) {
        this.escuelaRepository = escuelaRepository;
        this.escuelaMapper = escuelaMapper;
    }

    public List<EscuelaResponse> listar() {
        return escuelaRepository.listarTodas()
                .stream()
                .map(escuelaMapper::toResponse)
                .toList();
    }

    public EscuelaResponse obtenerPorId(Integer id) {
        EscuelaEntity entity = escuelaRepository.buscarPorId(id)
                .orElseThrow(() -> new EscuelaNotFoundException(id));
        return escuelaMapper.toResponse(entity);
    }

    public List<EscuelaResponse> buscarPorNombre(String nombre) {
        return escuelaRepository.buscarPorNombre(nombre)
                .stream()
                .map(escuelaMapper::toResponse)
                .toList();
    }

    @Transactional
    public EscuelaResponse registrar(EscuelaRequest request) {
        EscuelaEntity entity = escuelaMapper.toEntity(request);
        escuelaRepository.persist(entity);
        return escuelaMapper.toResponse(entity);
    }

    @Transactional
    public EscuelaResponse actualizar(Integer id, EscuelaRequest request) {
        EscuelaEntity entity = escuelaRepository.buscarPorId(id)
                .orElseThrow(() -> new EscuelaNotFoundException(id));
        escuelaMapper.updateEntity(entity, request);
        return escuelaMapper.toResponse(entity);
    }

    @Transactional
    public void eliminar(Integer id) {
        EscuelaEntity entity = escuelaRepository.buscarPorId(id)
                .orElseThrow(() -> new EscuelaNotFoundException(id));
        escuelaRepository.delete(entity);
    }
}
