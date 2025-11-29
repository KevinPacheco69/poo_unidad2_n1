package uni1a;

public class Cortometraje extends ContenidoAudiovisual {
    private String festival;

    public Cortometraje(String titulo, int duracion, String genero, String festival) {
        super(titulo, duracion, genero);
        this.festival = festival;
    }

    public String getFestival() { return festival; }
    public void setFestival(String festival) { this.festival = festival; }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del cortometraje:");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " minutos");
        System.out.println("Género: " + getGenero());
        System.out.println("Presentado en el festival: " + festival);
        System.out.println();
    }

    @Override
    public String toCSV() {
        // Cortometraje;titulo;duracion;genero;festival
        return String.join(";", "Cortometraje", getTitulo(), String.valueOf(getDuracionEnMinutos()), getGenero(), festival);
    }
}
