
 
package uni1a;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private final List<Investigador> investigadores = new ArrayList<>();

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public void agregarInvestigador(Investigador inv) {
        if (inv != null) investigadores.add(inv);
    }

    public List<Investigador> getInvestigadores() { return List.copyOf(investigadores); }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del documental:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Tema: " + this.tema);
        if (investigadores.isEmpty()) System.out.println("Investigadores: (ninguno)");
        else investigadores.forEach(Investigador::mostrarInfo);
        System.out.println();
    }

    @Override
    public String toCSV() {
        // Documental;titulo;duracion;genero;tema;inv1Name:esp|inv2Name:esp
        String invCsv = investigadores.stream()
                .map(i -> i.getNombre() + ":" + i.getEspecialidad())
                .collect(Collectors.joining("|"));
        return String.join(";", "Documental", getTitulo(), String.valueOf(getDuracionEnMinutos()), getGenero(), tema, invCsv);
    }
}
