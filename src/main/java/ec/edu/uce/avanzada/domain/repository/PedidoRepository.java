package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;

public interface PedidoRepository {

    public void create(Pedido pedido);
    public Pedido readById(Integer id);
    public void update(Pedido pedido);
    public void delete(Integer id);
    
}
