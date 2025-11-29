package uni1a;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContenidoAudiovisualTest {

    static class StubContenido extends ContenidoAudiovisual {
        public StubContenido(String t, int d, String g) {
            super(t, d, g);
        }
        @Override
        public void mostrarDetalles() {}
        @Override
        public String toCSV() {
            return "Stub;" + getTitulo();
        }
    }

    @Test
    void testGettersSetters() {
        StubContenido c = new StubContenido("Titulo", 10, "Accion");

        assertEquals("Titulo", c.getTitulo());
        assertEquals(10, c.getDuracionEnMinutos());
        assertEquals("Accion", c.getGenero());

        c.setTitulo("Nuevo");
        c.setDuracionEnMinutos(90);
        c.setGenero("Drama");

        assertEquals("Nuevo", c.getTitulo());
        assertEquals(90, c.getDuracionEnMinutos());
        assertEquals("Drama", c.getGenero());
    }

    @Test
    void testToString() {
        StubContenido c = new StubContenido("Titulo", 10, "Accion");
        assertTrue(c.toString().contains("Titulo"));
        assertTrue(c.toString().contains("10"));
        assertTrue(c.toString().contains("Accion"));
    }
}
