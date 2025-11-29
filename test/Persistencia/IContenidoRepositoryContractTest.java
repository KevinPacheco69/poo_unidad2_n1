package Persistencia;

import org.junit.jupiter.api.*;
import uni1a.*;

import java.io.File;
import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de contrato para todas las implementaciones de IContenidoRepository.
 * Las clases concretas deben extender este test y proveer createInstance().
 */
public abstract class IContenidoRepositoryContractTest {

    protected abstract IContenidoRepository createInstance();

    protected List<ContenidoAudiovisual> crearListaEjemplo() {
        List<ContenidoAudiovisual> lista = new ArrayList<>();

        Pelicula p = new Pelicula("Matrix", 136, "SciFi", "WB");
        p.agregarActor(new Actor("Keanu Reeves", "Neo"));
        lista.add(p);

        VideoYouTube v = new VideoYouTube("Trailer", 3, "Promo", 200000, "WB");
        lista.add(v);

        return lista;
    }

    @Test
    void testGuardarYCargarArchivo() throws IOException {
        IContenidoRepository repo = createInstance();
        File temp = File.createTempFile("contenido_test", ".csv");
        temp.deleteOnExit();

        List<ContenidoAudiovisual> original = crearListaEjemplo();

        // Guardar
        repo.guardarEnArchivo(temp, original);

        // Cargar
        List<ContenidoAudiovisual> cargado = repo.cargarDesdeArchivo(temp);

        assertEquals(original.size(), cargado.size());
        assertEquals(original.get(0).getTitulo(), cargado.get(0).getTitulo());
        assertEquals(original.get(1).getTitulo(), cargado.get(1).getTitulo());
    }

    @Test
    void testGuardarArchivoVacio() throws IOException {
        IContenidoRepository repo = createInstance();
        File temp = File.createTempFile("contenido_vacio", ".csv");
        temp.deleteOnExit();

        repo.guardarEnArchivo(temp, new ArrayList<>());

        List<ContenidoAudiovisual> cargado = repo.cargarDesdeArchivo(temp);

        assertTrue(cargado.isEmpty());
    }

    @Test
    void testCargarArchivoInexistente() {
        IContenidoRepository repo = createInstance();
        File archivo = new File("no_existe_abcdef.csv");

        assertThrows(IOException.class, () -> {
            repo.cargarDesdeArchivo(archivo);
        });
    }
}
