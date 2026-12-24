package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClienteService {

    @Inject
    ClienteRepository clienteRepository;

    public Cliente buscarPorId(Integer id){
        return clienteRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        clienteRepository.eliminar(id);
    }

    public void actualizar(Cliente cliente) {
        clienteRepository.actualizar(cliente);
    }

    public void crear(Cliente cliente) {
        clienteRepository.crear(cliente);
    }
}
