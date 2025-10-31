package uni1a;

public class VideoYouTube extends ContenidoAudiovisual {
    private int vistas;
    private String creador;

    public VideoYouTube(String titulo, int duracion, String genero, int vistas, String creador) {
        super(titulo, duracion, genero);
        this.vistas = vistas;
        this.creador = creador;
    }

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
}
