package ec.edu.uce.avanzada.application;


import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

    @Inject 
    PedidoRepository pedidoRepository;

    public void crear(Pedido pedido) {
        pedidoRepository.create(pedido);
    }
    public Pedido readById(Integer id) {
        return pedidoRepository.readById(id);
    }
    public void update(Pedido pedido) {
        pedidoRepository.update(pedido);
    }
    public void delete(Integer id) {
        pedidoRepository.delete(id);
    }
}
