package uni1a;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VideoYouTubeTest {

    @Test
    void testValores() {
        VideoYouTube v = new VideoYouTube("Review", 15, "Tech", 5000, "Carlos");

        assertEquals("Review", v.getTitulo());
        assertEquals(15, v.getDuracionEnMinutos());
        assertEquals("Tech", v.getGenero());
        assertEquals(5000, v.getVistas());
        assertEquals("Carlos", v.getCreador());
    }

    @Test
    void testCSV() {
        VideoYouTube v = new VideoYouTube("Review", 15, "Tech", 5000, "Carlos");

        assertEquals("VideoYouTube;Review;15;Tech;5000;Carlos", v.toCSV());
    }
}
