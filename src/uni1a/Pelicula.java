/**
 * Class Pelicula
 */
package uni1a;

// Subclase Pelicula que extiende de ContenidoAudiovisual
import java.util.ArrayList;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private ArrayList<Actor> artistas = new ArrayList<>();

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
    }

    public void agregarActor(Actor actor) {
        artistas.add(actor);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la película:");
        System.out.println("Título: " + getTitulo());
        System.out.println("Estudio: " + estudio);
        System.out.println("Artistas:");
        for (Actor a : artistas) {
            a.mostrarInfo();
        }
        System.out.println();
    }
}
