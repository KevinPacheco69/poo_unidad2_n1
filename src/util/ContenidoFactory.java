package util;


import java.util.*;
import uni1a.*;

public final class ContenidoFactory {

    private ContenidoFactory() {}

    public static Optional<ContenidoAudiovisual> parseLinea(String linea) {
        // campos por ';'
        String[] campos = linea.split(";", -1);
        if (campos.length < 1) return Optional.empty();
        String tipo = campos[0].trim();
        try {
            switch (tipo) {
                case "Pelicula":
                    // Pelicula;titulo;duracion;genero;estudio;actores(name:role|name:role)
                    String titulo = campos[1];
                    int dur = Integer.parseInt(campos[2]);
                    String genero = campos[3];
                    String estudio = campos.length > 4 ? campos[4] : "";
                    Pelicula p = new Pelicula(titulo, dur, genero, estudio);
                    if (campos.length > 5 && !campos[5].isEmpty()) {
                        String[] actores = campos[5].split("\\|");
                        for (String a : actores) {
                            String[] partes = a.split(":", 2);
                            if (partes.length == 2) p.agregarActor(new Actor(partes[0], partes[1]));
                        }
                    }
                    return Optional.of(p);

                case "VideoYouTube":
                    // VideoYouTube;titulo;duracion;genero;vistas;creador
                    titulo = campos[1];
                    dur = Integer.parseInt(campos[2]);
                    genero = campos[3];
                    int vistas = Integer.parseInt(campos[4]);
                    String creador = campos[5];
                    return Optional.of(new VideoYouTube(titulo, dur, genero, vistas, creador));

                case "Cortometraje":
                    // Cortometraje;titulo;duracion;genero;festival
                    titulo = campos[1];
                    dur = Integer.parseInt(campos[2]);
                    genero = campos[3];
                    String festival = campos.length > 4 ? campos[4] : "";
                    return Optional.of(new Cortometraje(titulo, dur, genero, festival));

                case "Documental":
                    // Documental;titulo;duracion;genero;tema;investigadores(name:esp|...)
                    titulo = campos[1];
                    dur = Integer.parseInt(campos[2]);
                    genero = campos[3];
                    String tema = campos.length > 4 ? campos[4] : "";
                    Documental doc = new Documental(titulo, dur, genero, tema);
                    if (campos.length > 5 && !campos[5].isEmpty()) {
                        String[] invs = campos[5].split("\\|");
                        for (String inv : invs) {
                            String[] partes = inv.split(":", 2);
                            if (partes.length == 2) doc.agregarInvestigador(new Investigador(partes[0], partes[1]));
                        }
                    }
                    return Optional.of(doc);

                case "SerieDeTV":
                    // SerieDeTV;titulo;duracion;genero;temporadas;season1Num-ep|season2Num-ep
                    titulo = campos[1];
                    dur = Integer.parseInt(campos[2]);
                    genero = campos[3];
                    int temporadas = Integer.parseInt(campos[4]);
                    SerieDeTV serie = new SerieDeTV(titulo, dur, genero, temporadas);
                    if (campos.length > 5 && !campos[5].isEmpty()) {
                        String[] seasons = campos[5].split("\\|");
                        for (String s : seasons) {
                            String[] pr = s.split("-", 2);
                            if (pr.length == 2) serie.agregarTemporada(new Season(Integer.parseInt(pr[0]), Integer.parseInt(pr[1])));
                        }
                    }
                    return Optional.of(serie);

                default:
                    return Optional.empty();
            }
        } catch (Exception ex) {
            System.err.println("Error parseando línea CSV: " + linea + " -> " + ex.getMessage());
            return Optional.empty();
        }
    }
}
