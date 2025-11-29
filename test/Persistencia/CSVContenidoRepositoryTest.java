package Persistencia;

import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.nio.file.Files;
import java.util.List;
import org.junit.jupiter.api.Test;
import uni1a.*;

public class CSVContenidoRepositoryTest {

    @Test
    public void testGuardarYCargar() throws Exception {
        // Archivo temporal que Java crea en el sistema
        File tmp = Files.createTempFile("contenidos_test", ".csv").toFile();
        tmp.deleteOnExit();

        CSVContenidoRepository repo = new CSVContenidoRepository();

        Pelicula p = new Pelicula("T", 90, "G", "EstudioX");
        p.agregarActor(new Actor("N","P"));

        // Guardar
        repo.guardarEnArchivo(tmp, List.of(p));

        // Cargar
        List<ContenidoAudiovisual> leidos = repo.cargarDesdeArchivo(tmp);

        assertEquals(1, leidos.size(), "Debe leerse un elemento");
        assertTrue(leidos.get(0) instanceof Pelicula, "El elemento leído debe ser Pelicula");

        Pelicula pLeida = (Pelicula) leidos.get(0);
        assertEquals("T", pLeida.getTitulo());
    }
}
