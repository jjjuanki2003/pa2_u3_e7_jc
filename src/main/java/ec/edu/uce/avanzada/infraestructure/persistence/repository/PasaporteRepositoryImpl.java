package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteRepositoryImpl implements PasaporteRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public Pasaporte buscarPorId(Integer id) {

        return entityManager.find(Pasaporte.class, id);

    }

    @Override
    public void eliminar(Integer id) {

        Pasaporte pasaporte = entityManager.find(Pasaporte.class, id);
        if (pasaporte != null) {
            entityManager.remove(pasaporte);
        }

    }

    @Override
    public void actualizar(Pasaporte pasaporte) {
        entityManager.merge(pasaporte);
    }

    @Override
    public void crear(Pasaporte pasaporte) {
        entityManager.persist(pasaporte);
    }

}
