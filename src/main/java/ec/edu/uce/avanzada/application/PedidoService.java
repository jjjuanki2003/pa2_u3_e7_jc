package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

    
    @Inject
    PedidoRepository pedidoRepository;

    public Pedido buscarPorId(Integer id){
        return pedidoRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        pedidoRepository.eliminar(id);
    }

    public void actualizar(Pedido pedido) {
        pedidoRepository.actualizar(pedido);
    }

    public void crear(Pedido pedido) {
        pedidoRepository.crear(pedido);
    }
}
