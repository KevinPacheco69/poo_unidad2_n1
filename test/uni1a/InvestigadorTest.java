package uni1a;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvestigadorTest {

    @Test
    void testValores() {
        Investigador i = new Investigador("Luis", "Fisica");

        assertEquals("Luis", i.getNombre());
        assertEquals("Fisica", i.getEspecialidad());
    }
}
