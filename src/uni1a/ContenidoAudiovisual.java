package uni1a;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Clase base refactorizada
 */
public abstract class ContenidoAudiovisual implements CSVSerializable {
    private static final AtomicInteger COUNTER = new AtomicInteger(1);

    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    protected ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this.id = COUNTER.getAndIncrement();
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public int getDuracionEnMinutos() { return duracionEnMinutos; }
    public void setDuracionEnMinutos(int duracionEnMinutos) { this.duracionEnMinutos = duracionEnMinutos; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public abstract void mostrarDetalles();

    
    @Override
    public abstract String toCSV();

    @Override
    public String toString() {
        return String.format("[%d] %s (%d min) - %s", id, titulo, duracionEnMinutos, genero);
    }
}
