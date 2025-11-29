package poo;


import mvc.AppController;
import mvc.ConsoleView;
import Persistencia.CSVContenidoRepository;

public class App {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        CSVContenidoRepository repo = new CSVContenidoRepository();
        AppController controller = new AppController(view, repo);
        controller.run();
    }
}
