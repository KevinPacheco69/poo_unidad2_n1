package uni1a;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SerieDeTV extends ContenidoAudiovisual {
    private int temporadas;
    private final List<Season> listaTemporadas = new ArrayList<>();

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int temporadas) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = temporadas;
    }

    public void agregarTemporada(Season t) { if (t != null) listaTemporadas.add(t); }

    public int getTemporadas() { return temporadas; }
    public void setTemporadas(int temporadas) { this.temporadas = temporadas; }

    public List<Season> getListaTemporadas() { return List.copyOf(listaTemporadas); }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la serie de TV:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Número de temporadas: " + this.temporadas);
        if (listaTemporadas.isEmpty()) System.out.println("Temporadas: (ninguna)");
        else listaTemporadas.forEach(Season::mostrarInfo);
        System.out.println();
    }

    @Override
    public String toCSV() {
        // SerieDeTV;titulo;duracion;genero;temporadas;1-10|2-10
        String seasonsCsv = listaTemporadas.stream()
                .map(s -> s.getNumero() + "-" + s.getCantidadEpisodios())
                .collect(Collectors.joining("|"));
        return String.join(";", "SerieDeTV", getTitulo(), String.valueOf(getDuracionEnMinutos()), getGenero(), String.valueOf(temporadas), seasonsCsv);
    }
}
