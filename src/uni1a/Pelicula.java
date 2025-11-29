
package uni1a;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private final List<Actor> artistas = new ArrayList<>();

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
    }

    public String getEstudio() { return estudio; }
    public void setEstudio(String estudio) { this.estudio = estudio; }

    public void agregarActor(Actor a) {
        if (a != null) artistas.add(a);
    }

    public List<Actor> getArtistas() { return List.copyOf(artistas); }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la película:");
        System.out.println("Título: " + getTitulo());
        System.out.println("Estudio: " + estudio);
        if (artistas.isEmpty()) System.out.println("Artistas: (ninguno)");
        else {
            System.out.println("Artistas:");
            artistas.forEach(Actor::mostrarInfo);
        }
        System.out.println();
    }

    @Override
    public String toCSV() {
        // Formato: Pelicula;titulo;duracion;genero;estudio;actor1Name:personaje|actor2Name:personaje
        String actoresCsv = artistas.stream()
                .map(a -> a.getNombre() + ":" + a.getPersonaje())
                .collect(Collectors.joining("|"));
        return String.join(";", "Pelicula", getTitulo(), String.valueOf(getDuracionEnMinutos()), getGenero(), estudio, actoresCsv);
    }
}
