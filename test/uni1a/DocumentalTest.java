package uni1a;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DocumentalTest {

    @Test
    void testAgregarInvestigador() {
        Documental d = new Documental("Planeta", 50, "Ciencia", "Oceanos");
        d.agregarInvestigador(new Investigador("Ana", "Biologia"));

        assertEquals(1, d.getInvestigadores().size());
    }

    @Test
    void testCSV() {
        Documental d = new Documental("Planeta", 50, "Ciencia", "Oceanos");
        d.agregarInvestigador(new Investigador("Ana", "Bio"));

        String csv = d.toCSV();
        assertEquals("Documental;Planeta;50;Ciencia;Oceanos;Ana:Bio", csv);
    }
}
