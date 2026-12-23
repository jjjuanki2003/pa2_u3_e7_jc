package ec.edu.uce.avanzada;

import java.time.LocalDateTime;

import ec.edu.uce.avanzada.application.DevolucionService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Devolucion;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;
    @Inject
    private PasaporteService pasaporteService;;
    @Inject
    private DevolucionService devolucionService;
    @Inject PedidoService pedidoService;
    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
    @Override
    public int run(String... args) throws Exception {
        
        //insertar persona sin paasaporte
        /* Persona p1 = new Persona();
        p1.setCedula("1754103164");
        p1.setNombre("Juan Carlos");
        this.personaService.crear(p1); */
        //insertar persona con su pasaporte
        /* Persona p3 = new Persona();
        p3.setCedula("170143164");
        p3.setNombre("Camilo Carlos"); */
        /* this.personaService.crear(p3);  comanto pero tengo que generar un desencadenamiento en cascada*/
        
        /* Pasaporte pas3 = new Pasaporte();
        pas3.setNumero("12345678");
        pas3.setFechaEmision(LocalDate.now());
        pas3.setPersona(p3);
        this.pasaporteService.crear(pas3);
      

        Persona persona = this.personaService.buscarPorId(1);
        System.out.println(persona.toString());

        Pasaporte pasaporte = this.pasaporteService.buscarPorId(1);
        System.out.println(pasaporte.toString());
        */

        Pedido ped1 = new Pedido();
        ped1.setNumeroOrden("PED01");
        ped1.setFechaPedido(LocalDateTime.now());
        ped1.setTotal(900.00);
        ped1.setMetodoPago("Efectivo");
        ped1.setDireccionEnvio("San Juan de Calderón");

        Devolucion dev1 = new Devolucion();
        dev1.setMotivo("No se entregó a tiempo");
        dev1.setFechaDevolucion(LocalDateTime.now());
        dev1.setMontoDevuelto(850.00);
        dev1.setPedido(ped1);
        devolucionService.crear(dev1);

        Pedido pedBuscar = pedidoService.readById(1);
        System.out.println(pedBuscar.toString());

        Devolucion devBuscar = devolucionService.readById(1);
        System.out.println(devBuscar.toString());

        return 0;
    }

}
