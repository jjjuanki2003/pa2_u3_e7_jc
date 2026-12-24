package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    @Inject
    private ClienteService clienteService;

    @Inject 
    PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Pasaporte pasaporte = this.pasaporteService.buscarPorId(1);
        System.out.println(pasaporte.getNumero());
        System.out.println(pasaporte.getFechaEmision());

        Cliente cliente = new Cliente();
        cliente.setNombre("Juan");
        cliente.setCedula("1754103164");

        Pedido pedido = new Pedido();
        pedido.setNumero("PED01");
        pedido.setFecha(LocalDate.now());
        pedido.setCliente(cliente);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(pedido);
        cliente.setPedidos(pedidos);

        this.clienteService.crear(cliente);

        Cliente buscarCliente = clienteService.buscarPorId(1);
        System.out.println(buscarCliente.toString());

        Pedido buscarPedido = pedidoService.buscarPorId(1);
        System.out.println(buscarPedido.toString());


        return 0;
    }
}