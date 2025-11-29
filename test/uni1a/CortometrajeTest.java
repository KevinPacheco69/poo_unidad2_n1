package uni1a;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CortometrajeTest {

    @Test
    void testValores() {
        Cortometraje c = new Cortometraje("Corto", 12, "Drama", "Cannes");

        assertEquals("Corto", c.getTitulo());
        assertEquals(12, c.getDuracionEnMinutos());
        assertEquals("Drama", c.getGenero());
        assertEquals("Cannes", c.getFestival());
    }

    @Test
    void testSetFestival() {
        Cortometraje c = new Cortometraje("Corto", 12, "Drama", "Cannes");
        c.setFestival("Venecia");
        assertEquals("Venecia", c.getFestival());
    }

    @Test
    void testCSV() {
        Cortometraje c = new Cortometraje("Corto", 12, "Drama", "Cannes");
        String csv = c.toCSV();

        assertEquals("Cortometraje;Corto;12;Drama;Cannes", csv);
    }
}
