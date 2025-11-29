package uni1a;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ActorTest {

    @Test
    void testValores() {
        Actor a = new Actor("Keanu Reeves", "Neo");

        assertEquals("Keanu Reeves", a.getNombre());
        assertEquals("Neo", a.getPersonaje());
    }
}
