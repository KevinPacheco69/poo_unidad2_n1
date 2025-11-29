package uni1a;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SeasonTest {

    @Test
    void testValores() {
        Season s = new Season(1, 10);

        assertEquals(1, s.getNumero());
        assertEquals(10, s.getCantidadEpisodios());
    }
}
