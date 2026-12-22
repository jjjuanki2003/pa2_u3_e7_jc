package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository  {

    @Inject
    EntityManager entityManager;


    @Override
    public Persona buscarPorId(Integer id) {
        return entityManager.find(Persona.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Persona persona = entityManager.find(Persona.class, id);
        if (persona != null) {
            entityManager.remove(persona);
        }
    }

    @Override
    public void actualizar(Persona persona) {
        entityManager.merge(persona);
    }

    @Override
    public void crear(Persona persona) {
        entityManager.persist(persona);
    }


}
