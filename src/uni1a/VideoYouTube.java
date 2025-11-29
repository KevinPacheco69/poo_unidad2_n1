package uni1a;

public class VideoYouTube extends ContenidoAudiovisual {
    private int vistas;
    private String creador;

    public VideoYouTube(String titulo, int duracion, String genero, int vistas, String creador) {
        super(titulo, duracion, genero);
        this.vistas = vistas;
        this.creador = creador;
    }

    public int getVistas() { return vistas; }
    public String getCreador() { return creador; }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del video de YouTube:");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " minutos");
        System.out.println("Género: " + getGenero());
        System.out.println("Creador: " + creador);
        System.out.println("Vistas: " + vistas);
        System.out.println();
    }

    @Override
    public String toCSV() {
        // VideoYouTube;titulo;duracion;genero;vistas;creador
        return String.join(";", "VideoYouTube", getTitulo(), String.valueOf(getDuracionEnMinutos()), getGenero(), String.valueOf(vistas), creador);
    }
}
