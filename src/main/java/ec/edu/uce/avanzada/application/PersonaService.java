package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
@ApplicationScoped
public class PersonaService {

    @Inject
    PersonaRepository personaRepository;

    public void crear(Persona persona) {
        personaRepository.crear(persona);
    }

    public Persona buscarPorId(Integer id) {
        return personaRepository.buscarPorId(id);
    }   

    public void eliminar(Integer id) {
        personaRepository.eliminar(id);
    }   

    public void actualizar(Persona persona) {
        personaRepository.actualizar(persona);
    }   
    
}
