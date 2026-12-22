package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PasaporteService {

    @Inject
    PasaporteRepository pasaporteRepository;

    public void crear(Pasaporte pasaporte) {
        pasaporteRepository.crear(pasaporte);
    }   

    public Pasaporte buscarPorId(Integer id) {
        return pasaporteRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        pasaporteRepository.eliminar(id);
    }

    public void actualizar(Pasaporte pasaporte) {
        pasaporteRepository.actualizar(pasaporte);
    }
    

}
