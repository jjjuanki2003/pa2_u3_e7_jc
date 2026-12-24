package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public Pedido buscarPorId(Integer id) {
        return entityManager.find(Pedido.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Pedido pedido = entityManager.find(Pedido.class, id);
        if (pedido != null) {
            entityManager.remove(pedido);
        }
    }

    @Override
    public void actualizar(Pedido pedido) {
        entityManager.merge(pedido);
    }

    @Override
    public void crear(Pedido pedido) {
        entityManager.persist(pedido);
    }

}
