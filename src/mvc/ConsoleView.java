package mvc;

import java.util.List;
import java.util.Scanner;
import uni1a.ContenidoAudiovisual;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public int mostrarMenuPrincipal() {
        System.out.println("=== GESTIÓN DE CONTENIDOS AUDIOVISUALES ===");
        System.out.println("1) Cargar desde CSV");
        System.out.println("2) Guardar a CSV");
        System.out.println("3) Listar contenidos");
        System.out.println("4) Agregar ejemplo (demo)");
        System.out.println("0) Salir");
        System.out.print("Seleccione opción: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (Exception e) {
            return -1;
        }
    }

    public String pedirRuta(String mensaje) {
        System.out.print(mensaje + ": ");
        return scanner.nextLine().trim();
    }

    public void mostrarLista(List<ContenidoAudiovisual> lista) {
        if (lista.isEmpty()) {
            System.out.println("(No hay contenidos)");
            return;
        }
        lista.forEach(ContenidoAudiovisual::mostrarDetalles);
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}
