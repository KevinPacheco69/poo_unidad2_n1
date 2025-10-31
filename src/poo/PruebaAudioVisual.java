package poo;

import uni1a.*;

public class PruebaAudioVisual {

    public static void main(String[] args) {

        //  Crear una película
        Pelicula pelicula = new Pelicula("Avatar", 162, "Ciencia ficción", "20th Century Studios");
        pelicula.agregarActor(new Actor("Sam Worthington", "Jake Sully"));
        pelicula.agregarActor(new Actor("Zoe Saldaña", "Neytiri"));

        //  Crear una serie de TV
        SerieDeTV serie = new SerieDeTV("Game of Thrones", 60, "Fantasía", 8);
        Season temporada1 = new Season(1, 10);
        Season temporada2 = new Season(2, 10);
        serie.agregarTemporada(temporada1);
        serie.agregarTemporada(temporada2);

        // Crear un documental
        Documental docu = new Documental("Cosmos", 45, "Ciencia", "Astronomía");
        docu.agregarInvestigador(new Investigador("Neil deGrasse Tyson", "Astrofísica"));
        docu.agregarInvestigador(new Investigador("Carl Sagan", "Cosmología"));

        //  Crear un video de YouTube
        VideoYouTube video = new VideoYouTube("Aprendiendo Java", 15, "Educativo", 250000, "CodeAcademy");

        //  Crear un cortometraje
        Cortometraje corto = new Cortometraje("Luna Roja", 20, "Drama", "Cannes Film Festival");

        //  Mostrar todos los contenidos audiovisuales
        ContenidoAudiovisual[] contenidos = { pelicula, serie, docu, video, corto };

        System.out.println("========== LISTADO DE CONTENIDOS AUDIOVISUALES ==========\n");

        for (ContenidoAudiovisual c : contenidos) {
            c.mostrarDetalles();
        }

    }
}
