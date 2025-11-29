package Persistencia;


import java.io.*;
import java.util.*;
import uni1a.*;
import util.ContenidoFactory;

public class CSVContenidoRepository implements IContenidoRepository {

    private final String charset = "UTF-8";

    @Override
    public List<ContenidoAudiovisual> cargarDesdeArchivo(File file) throws IOException {
        List<ContenidoAudiovisual> result = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                Optional<ContenidoAudiovisual> parsed = ContenidoFactory.parseLinea(line);
                parsed.ifPresent(result::add);
            }
        }
        return result;
    }

    @Override
    public void guardarEnArchivo(File file, List<ContenidoAudiovisual> lista) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset))) {
            for (ContenidoAudiovisual c : lista) {
                bw.write(c.toCSV());
                bw.newLine();
            }
        }
    }
}
