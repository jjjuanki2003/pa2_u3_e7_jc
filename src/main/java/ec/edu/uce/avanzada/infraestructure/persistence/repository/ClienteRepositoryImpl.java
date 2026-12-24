package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public Cliente buscarPorId(Integer id) {
        return entityManager.find(Cliente.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Cliente cliente = entityManager.find(Cliente.class, id);
        if (cliente != null) {
            entityManager.remove(cliente);
        }
    }

    @Override
    public void actualizar(Cliente cliente) {
        entityManager.merge(cliente);
    }

    @Override
    public void crear(Cliente cliente) {
        entityManager.persist(cliente);
    }

}
