package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SerieTVTest {

    @Test
    public void testAgregarTemporadaYToCSV() {

        // Se usa el constructor CORRECTO
        SerieDeTV serie = new SerieDeTV("MiSerie", 45, "Drama", 2);

        // Temporadas reales
        Season t1 = new Season(1, 10);
        Season t2 = new Season(2, 8);

        serie.agregarTemporada(t1);
        serie.agregarTemporada(t2);

        String csv = serie.toCSV();

        assertTrue(csv.startsWith("SerieDeTV;MiSerie;45;Drama;2"),
                   "CSV debe comenzar con el encabezado correcto");

        assertTrue(csv.contains("1-10"), "CSV debe contener 1-10");
        assertTrue(csv.contains("2-8"), "CSV debe contener 2-8");
    }
}
