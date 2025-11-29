package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PeliculaTest {

    @Test
    public void testAgregarActorYToCSV() {
        Pelicula p = new Pelicula("Prueba1", 100, "Test", "StudioX");
        p.agregarActor(new Actor("A1", "R1"));
        p.agregarActor(new Actor("A2", "R2"));

        String csv = p.toCSV();

        assertTrue(csv.startsWith("Pelicula;Prueba1;100;Test;StudioX"),
                   "CSV debe comenzar con el encabezado correcto");

        assertTrue(csv.contains("A1:R1"), "CSV debe contener A1:R1");
        assertTrue(csv.contains("A2:R2"), "CSV debe contener A2:R2");
    }
}

