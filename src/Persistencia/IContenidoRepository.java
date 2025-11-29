package Persistencia;

import java.io.File;
import java.io.IOException;
import java.util.List;
import uni1a.ContenidoAudiovisual;

public interface IContenidoRepository {
    List<ContenidoAudiovisual> cargarDesdeArchivo(File file) throws IOException;
    void guardarEnArchivo(File file, List<ContenidoAudiovisual> lista) throws IOException;
}
