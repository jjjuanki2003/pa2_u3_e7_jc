package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Devolucion;

public interface DevolucionRepository {

    public void create(Devolucion devolucion);
    public Devolucion readById(Integer id);
    public void update(Devolucion devolucion);
    public void delete(Integer id);
    
}
