package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Devolucion;
import ec.edu.uce.avanzada.domain.repository.DevolucionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DevolucionRepositoryImpl implements DevolucionRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void create(Devolucion devolucion) {
        entityManager.persist(devolucion);
    }

    @Override
    public Devolucion readById(Integer id) {
        return entityManager.find(Devolucion.class, id);
    }

    @Override
    public void update(Devolucion pedido) {
        entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {

        Devolucion devolucion = readById(id);
        if(devolucion != null) {
            entityManager.remove(devolucion);
        }
        
    }


}
