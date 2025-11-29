package mvc;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import Persistencia.CSVContenidoRepository;
import Persistencia.IContenidoRepository;
import uni1a.*;

public class AppController {
    private final ConsoleView view;
    private final IContenidoRepository repo;
    private final List<ContenidoAudiovisual> contenidos = new ArrayList<>();

    public AppController(ConsoleView view, IContenidoRepository repo) {
        this.view = view;
        this.repo = repo;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int opt = view.mostrarMenuPrincipal();
            switch (opt) {
                case 1:
                    cargar();
                    break;
                case 2:
                    guardar();
                    break;
                case 3:
                    view.mostrarLista(contenidos);
                    break;
                case 4:
                    demoAgregarEjemplos();
                    view.mostrarMensaje("Se agregaron contenidos de ejemplo.");
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    view.mostrarMensaje("Opción inválida.");
            }
        }
    }

    private void cargar() {
        String ruta = view.pedirRuta("Ruta archivo CSV a cargar");
        try {
            File f = new File(ruta);
            List<ContenidoAudiovisual> leidos = repo.cargarDesdeArchivo(f);
            contenidos.clear();
            contenidos.addAll(leidos);
            view.mostrarMensaje("Cargado " + leidos.size() + " elementos.");
        } catch (Exception e) {
            view.mostrarMensaje("Error cargando archivo: " + e.getMessage());
        }
    }

    private void guardar() {
        String ruta = view.pedirRuta("Ruta archivo CSV donde guardar");
        try {
            File f = new File(ruta);
            repo.guardarEnArchivo(f, contenidos);
            view.mostrarMensaje("Guardado correctamente.");
        } catch (Exception e) {
            view.mostrarMensaje("Error guardando archivo: " + e.getMessage());
        }
    }

    private void demoAgregarEjemplos() {
        Pelicula p = new Pelicula("Avatar", 162, "Ciencia ficción", "20th Century Studios");
        p.agregarActor(new Actor("Sam Worthington", "Jake Sully"));
        p.agregarActor(new Actor("Zoe Saldaña", "Neytiri"));
        contenidos.add(p);

        SerieDeTV serie = new SerieDeTV("Game of Thrones", 60, "Fantasía", 8);
        serie.agregarTemporada(new Season(1, 10));
        serie.agregarTemporada(new Season(2, 10));
        contenidos.add(serie);

        Documental doc = new Documental("Cosmos", 45, "Ciencia", "Astronomía");
        doc.agregarInvestigador(new Investigador("Neil deGrasse Tyson", "Astrofísica"));
        contenidos.add(doc);

        contenidos.add(new VideoYouTube("Aprendiendo Java", 15, "Educativo", 250000, "CodeAcademy"));
        contenidos.add(new Cortometraje("Luna Roja", 20, "Drama", "Cannes Film Festival"));
    }
}
