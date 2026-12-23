package ec.edu.uce.avanzada.application;


import ec.edu.uce.avanzada.domain.model.Devolucion;
import ec.edu.uce.avanzada.domain.repository.DevolucionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DevolucionService {


    @Inject 
    DevolucionRepository devolucionRepository;

    public void crear(Devolucion devolucion) {
        devolucionRepository.create(devolucion);
    }
    public Devolucion readById(Integer id) {
        return devolucionRepository.readById(id);
    }
    public void update(Devolucion devolucion) {
        devolucionRepository.update(devolucion);
    }
    public void delete(Integer id) {
        devolucionRepository.delete(id);
    }
}
