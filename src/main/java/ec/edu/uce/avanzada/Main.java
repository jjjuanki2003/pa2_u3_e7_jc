package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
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
         */

        Persona persona = this.personaService.buscarPorId(1);
        System.out.println(persona.toString());

        Pasaporte pasaporte = this.pasaporteService.buscarPorId(1);
        System.out.println(pasaporte.toString());

        return 0;
    }

}
