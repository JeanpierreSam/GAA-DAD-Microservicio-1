package pe.edu.upeu.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entities.EscuelaEntity;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class EscuelaRepository implements PanacheRepositoryBase<EscuelaEntity, Integer> {

    public List<EscuelaEntity> listarTodas() {
        return listAll();
    }

    public Optional<EscuelaEntity> buscarPorId(Integer id) {
        return findByIdOptional(id);
    }

    public List<EscuelaEntity> buscarPorNombre(String nombre) {
        return find("lower(nombre) like lower(?1)", "%" + nombre + "%").list();
    }
}
